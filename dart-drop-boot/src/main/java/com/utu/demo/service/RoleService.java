package com.utu.demo.service;

import com.utu.demo.domain.Administrator;
import com.utu.demo.mapper.RoleMapper;
import com.utu.demo.model.Authority;
import com.utu.demo.model.Role;
import com.utu.demo.model.RoleAuthority;
import com.utu.demo.model.RoleVo;
import com.utu.demo.repository.AdministratorRepository;
import com.utu.demo.repository.AuthorityRepository;
import com.utu.demo.repository.RoleAuthorityRepository;
import com.utu.demo.repository.RoleRepository;
import com.utu.demo.util.ApplicationUtils;
import com.utu.demo.util.Const;
import com.utu.demo.util.JsonResult;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.util.*;

@Service
public class RoleService {

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private AuthorityRepository authorityRepository;

    @Autowired
    private RoleAuthorityRepository roleAuthorityRepository;

    @Autowired
    private RoleMapper roleMapper;

    @Autowired
    private AdministratorRepository administratorRepository;

    public Map<String,Object> selectRoleByRoleId(Long id){
        Map<String,Object> map = new HashMap<>();
        map.put("role",roleRepository.findById(id).get());
        return map;
    }

    public Role findById(Long id){
        return roleRepository.findById(id).get();
    }

    /*public JsonResult queryRole() {
        List<RoleVo> roles = roleRepository.selectAllRole();
        return JsonResult.result("roles",roles);
    }*/

    public JsonResult deleteRoleCheck(Long id) {
        RoleVo roleVo = roleMapper.selectAccountById(id);
        if(null != roleVo.getNum() && !StringUtils.isEmpty(roleVo.getAccount())){
            return JsonResult.success("该角色绑定了"+roleVo.getAccount()+"这"+roleVo.getNum()+"个账号你确定要删除吗？");
        }else{
            return JsonResult.success("你确定要删除角色吗？");
        }
    }

    public JsonResult deleteRole(Long id) {
        if(null != id){
            if(roleMapper.deleteByPrimaryKey(id) >0){
                if(roleAuthorityRepository.deleteByRoleId(id) >0){
                    List<Administrator> admins = administratorRepository.findAllByRoleId(id);
                    if(ApplicationUtils.CollectionIsNotEmpty(admins)){
                        int count = 0;
                        for(Administrator admin : admins){
                            administratorRepository.updateRoleIdById(admin.getAdminId());
                            count++;
                        }
                        if(count == admins.size()){
                            return JsonResult.success("角色删除成功！");
                        }else{
                            return  JsonResult.fail("角色删除失败！");
                        }
                    }
                    return JsonResult.success("角色删除成功！");
                }
                return JsonResult.fail("角色删除失败！");
            }
            return JsonResult.fail("角色删除失败！");
        }
        return JsonResult.fail("角色删除失败！");
    }

    public List<Map<String,Object>> getAuthList() {
        //获得一级权限
        List<Authority> auths = authorityRepository.findAllByAuthLevel(Const.top_auth_level);
        if(ApplicationUtils.CollectionIsNotEmpty(auths)){
            List<Map<String,Object>> authList = new ArrayList<>();
            for(Authority auth : auths){
                HashMap<String,Object> map = new HashMap<>();
                map.put("id",auth.getId());
                map.put("name",auth.getAuthName());
                map.put("child",child(auth.getId()));
                authList.add(map);
            }
            return authList;
        }
        return null;
    }

    /**
     * 递归获取每一个一级权限下的子集
     **/
    private List<Map<String,Object>> child(Long id){
        //通过id查询子集
        List<Authority> auths = authorityRepository.findAllByParentId(id);
        //不存在子集直接返回null
        if(ApplicationUtils.CollectionIsEmpty(auths)){
            return null;
        }

        List<Map<String,Object>> list = new ArrayList<>();
        //存在则遍历子集
        for(Authority auth : auths){
            //组装需要的数据
            HashMap<String, Object> map = new HashMap<>();
            map.put("id", auth.getId());
            map.put("name", auth.getAuthName());
            map.put("checked",false);
            //继续递归获取下一个子集
            List<Map<String,Object>> childList = child(auth.getId());
            if(null != childList){
                map.put("child",childList);
            }
            list.add(map);
        }
        return list;
    }


    @Transactional
    public JsonResult submit(Role role,Long[] auths) {
        //封装批量插入的角色权限关系数据
        List<RoleAuthority> list = new ArrayList<>();

        //新增
        if(null == role.getId()){
            role.setCreateDate(new Date());
            roleRepository.save(role);
            list = getRoleAuths(role.getId(), auths, list);
            roleAuthorityRepository.saveAll(list);
            return  JsonResult.success("添加角色成功！");
        }

        //修改
        Role r = roleRepository.findById(role.getId()).get();
        r.setModifiedDate(new Date());
        r.setRoleName(role.getRoleName());
        r.setMemo(role.getMemo());
        List<Long> authList = roleAuthorityRepository.findAuthIdByRoleId(r.getId());
        if(null != authList && authList.size() >0){
            Role role1 = roleRepository.save(r);
            if(role1 != null && roleAuthorityRepository.deleteByRoleId(r.getId()) > 0){
                list = getRoleAuths(r.getId(),auths,list);
                roleAuthorityRepository.saveAll(list);
                return  JsonResult.success("添加角色成功！");
            }
        }else{
            Role role1 = roleRepository.save(r);
            if(role1 != null){
                list = getRoleAuths(r.getId(),auths,list);
                roleAuthorityRepository.saveAll(list);
                return JsonResult.success("修改角色成功！");
            }
        }
        return JsonResult.fail("修改角色失败！");
    }

    public JsonResult findRoleAll() {
        return JsonResult.result(roleRepository.queryRoleAll());
    }

    private List<RoleAuthority> getRoleAuths(Long roleId, Long[] auths, List<RoleAuthority> list) {
        if(null != roleId && null != auths && auths.length > 0){
            for(Long auth : auths){
                RoleAuthority roleAuth = new RoleAuthority();
                roleAuth.setRoleId(roleId);
                roleAuth.setAuthId(auth);
                list.add(roleAuth);
            }
        }
        return list;
    }

}

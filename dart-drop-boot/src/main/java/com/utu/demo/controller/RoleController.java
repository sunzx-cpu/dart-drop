package com.utu.demo.controller;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.utu.demo.domain.DataForGrid;
import com.utu.demo.model.Authority;
import com.utu.demo.model.Role;
import com.utu.demo.model.RoleVo;
import com.utu.demo.repository.RoleRepository;
import com.utu.demo.service.AuthorityService;
import com.utu.demo.service.RoleService;
import com.utu.demo.util.Const;
import com.utu.demo.util.JsonResult;
import com.utu.demo.util.SessionAttributeSign;
import com.utu.demo.util.StringUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import java.lang.reflect.Constructor;
import java.math.BigInteger;
import java.util.*;

/**
 * @author lmm
 * @description 角色权限控制器
 * @date 2019/1/25 13:49
 */
@Controller
@RequestMapping("/role")
public class RoleController {
    @Autowired
    private RoleService roleService;
    @Autowired
    private RoleRepository roleRepository;
    @Autowired
    private AuthorityService authorityService;



    /**
     * @author lmm
     * @description 角色列表
     * @date 2019/1/25
     * @param
     * @return com.toy.utils.R
     **/
    @PostMapping("/queryRole")
    @ResponseBody
    public DataForGrid queryRole(String page, String rows) throws Exception {
        int pageNum = 1, pageSize = 10;
        if (StringUtil.isNotEmpty(page))
            pageNum = Integer.parseInt(page);
        if (StringUtil.isNotEmpty(rows))
            pageSize = Integer.parseInt(rows);
       // Sort sort = new Sort(Sort.Direction.DESC,"create_date"); //创建时间升序排序
        Pageable pageable = PageRequest.of(pageNum-1,pageSize);
        Page<Role> roles = roleRepository.selectAllRole(pageable);
        List<Role> as = roles.getContent();

        /*List<Role> roleList = new ArrayList<>();

        for (Object[] objects : roles.getContent()) {
            Role dto1 = new Role();
            dto1.setId(Long.valueOf(objects[0].toString()));
            dto1.setRoleName((String) objects[1]);
            dto1.setRoleLevel((Integer) objects[2]);
            dto1.setRoleSign((String) objects[3]);
            dto1.setMemo((String) objects[4]);
            dto1.setCreateDate((Date) objects[5]);
            dto1.setModifiedDate((Date) objects[6]);
            dto1.setNum((Long) objects[8]);
            dto1.setAccount((String) objects[9]);
            roleList.add(dto1);
        }*/

        DataForGrid dataForGrid = new DataForGrid();
        dataForGrid.setData(as);
        dataForGrid.setTotal((int)roleRepository.count());
        return dataForGrid;
    }

    /**
     * @author lmm
     * @description 通过id获取角色信息
     * @date 2019/2/20
     * @param id
     * @return java.util.Map<java.lang.String,java.lang.Object>
     **/
    @GetMapping("/findRoleById")
    @ResponseBody
    public Map<String,Object> findRoleById(Long id){
        return roleService.selectRoleByRoleId(id);
    }

    /**
     * @author lmm
     * @description 角色保存
     * @date 2019/2/14
     * @param role
     * @return com.toy.utils.R
     **/
    @PostMapping("/submit")
    @ResponseBody
    public JsonResult submit(Role role, @RequestParam(value = "auths[]") Long[] auths){
        return roleService.submit(role,auths);
    }

    /**
     * @author lmm
     * @description 角色删除校验
     * @date 2019/1/25
     * @param id
     * @return com.toy.utils.R
     **/
    @PostMapping("/deleteRoleCheck")
    @ResponseBody
    public JsonResult deleteRoleCheck(Long id){
        return roleService.deleteRoleCheck(id);
    }

    /**
     * @author lmm
     * @description 删除角色
     * @date 2019/1/25
     * @param id
     * @return com.toy.utils.R
     **/
    @PostMapping("/deleteRole")
    @ResponseBody
    public JsonResult deleteRole(Long id){
        return roleService.deleteRole(id);
    }

    @GetMapping("/findRoleAll")
    @ResponseBody
    public JsonResult findRoleAll(){
        return roleService.findRoleAll();
    }

    /**
     * 测试鬼才
     * @return
     */
    @GetMapping("/test")
    @ResponseBody
    public JsonResult test() throws Exception {
        Pageable pageable = PageRequest.of(0,5);

        Page<Role> roles = roleRepository.selectAllRole(pageable);


        return JsonResult.result(roles.getContent());
    }


    /***
     *  获取 权限tree
     * @param roleId
     * @param request
     * @return
     */
    @PostMapping("/authTree")
    @ResponseBody
    public JsonResult authTree(
            @RequestParam(required = false, value = "roleId") Long roleId, HttpServletRequest request) {

        Role currRole=(Role) request.getSession().getAttribute( SessionAttributeSign.CURRENT_ACCOUNT_ROLE);

        List<Authority> currAuthList=authorityService.findAuthorityByRoleId(currRole.getId());

        List<Authority> roleAuthList=new ArrayList<>();
        String adminFlag = "";//超级管理员标识
        if(null != roleId){
            roleAuthList=authorityService.findAuthorityByRoleId(roleId);
            Role role = roleService.findById(roleId);
            adminFlag = role.getRoleSign();
        }

        List<Authority> allAuthList=authorityService.selectAllAuth();

        List<Map<String, Object>> nodeList=new ArrayList<>();

        for(Authority auth:allAuthList){
            Map<String, Object> node=new HashMap<>();
            node.put("id", auth.getId());
            node.put("pId", auth.getParentId());
            node.put("name", auth.getAuthName());
            node.put("open", true);

            boolean chkDisabled=true;

            for(Authority currAuth :currAuthList){
                if(!Const.admin_role_sign.equals(adminFlag) && auth.getId().equals(currAuth.getId())){
                    chkDisabled=false;
                }
            }

            node.put("chkDisabled", chkDisabled);

            boolean checked=false;
            for(Authority roleAuth :roleAuthList){
                if(auth.getId().equals(roleAuth.getId())){
                    checked=true;
                }
            }
            node.put("checked", checked);

            nodeList.add(node);
        }

        return JsonResult.result(nodeList);
    }

}

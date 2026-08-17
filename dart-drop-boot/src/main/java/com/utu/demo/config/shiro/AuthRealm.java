package com.utu.demo.config.shiro;

import com.utu.demo.domain.Administrator;
import com.utu.demo.model.Authority;
import com.utu.demo.model.Role;
import com.utu.demo.service.AdministratorService;
import com.utu.demo.service.AuthorityService;
import com.utu.demo.service.RoleService;
import com.utu.demo.util.AliPay.MD5Utils;
import org.apache.shiro.authc.AuthenticationException;
import org.apache.shiro.authc.AuthenticationInfo;
import org.apache.shiro.authc.AuthenticationToken;
import org.apache.shiro.authc.SimpleAuthenticationInfo;
import org.apache.shiro.authz.AuthorizationInfo;
import org.apache.shiro.authz.SimpleAuthorizationInfo;
import org.apache.shiro.realm.AuthorizingRealm;
import org.apache.shiro.subject.PrincipalCollection;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

/**
 * @author lmm
 * @description 用户身份验证,授权 Realm 组件
 * @date 2019/1/29
 * @param
 * @return
 **/
public class AuthRealm extends AuthorizingRealm {

    @Autowired
    private AdministratorService administratorService;

    @Autowired
    private RoleService roleService;

    @Autowired
    private AuthorityService authorityService;

    /**
     * 权限检查
     */
    @Override
    protected AuthorizationInfo doGetAuthorizationInfo(PrincipalCollection principals) {
        SimpleAuthorizationInfo authorizationInfo = new SimpleAuthorizationInfo();
        String adminName = String.valueOf(principals.getPrimaryPrincipal());

        final Administrator admin = administratorService.selectByName(adminName);

        final Role role = roleService.findById(admin.getRoleId());
        if (null != role) {
            // 添加角色
            authorizationInfo.addRole(role.getRoleSign());

            final List<Authority> authorityList = authorityService.findAuthorityByRoleId(role.getId());
            for (Authority permission : authorityList) {
                // 添加权限
                authorizationInfo.addStringPermission(permission.getAuthSign());
            }
        }
        
        return authorizationInfo;
    }

    /**
     * 登录验证
     */
    @Override
    protected AuthenticationInfo doGetAuthenticationInfo(AuthenticationToken token) throws AuthenticationException {
        String username = String.valueOf(token.getPrincipal());
        String password = new String((char[]) token.getCredentials());

        final Administrator admin = administratorService.findByNameAndPwd(username, MD5Utils.getMD5(password));
        if (admin == null) {
            throw new AuthenticationException("用户名或密码错误.");
        }else{
        	if(!admin.getStatus() == true && !admin.getAdminName().equals("admin")){
                throw new AuthenticationException("账号已停用，请联系管理员.");
        	}
        }
        SimpleAuthenticationInfo authenticationInfo = new SimpleAuthenticationInfo(username, password, getName());
        return authenticationInfo;
    }

}

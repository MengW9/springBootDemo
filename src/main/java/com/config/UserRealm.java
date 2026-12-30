package com.config;

import org.apache.shiro.authc.*;
import org.apache.shiro.authz.AuthorizationInfo;
import org.apache.shiro.realm.AuthorizingRealm;
import org.apache.shiro.subject.PrincipalCollection;

/**
 * @author:Meng
 * @date: 2019-07-01
 * @time: 13:12
 */
public class UserRealm extends AuthorizingRealm {
    /**
     * 执行授权逻辑
     */
    @Override
    protected AuthorizationInfo doGetAuthorizationInfo(PrincipalCollection principalCollection) {
        return null;
    }

    /**
     * 执行认证逻辑
     */
    @Override
    protected AuthenticationInfo doGetAuthenticationInfo(AuthenticationToken arg0) throws AuthenticationException {
        // 示例账户（实际项目应从数据库/配置中心读取并加盐哈希校验）
        String name = "yofc";
        String password = "123456";

        UsernamePasswordToken token = (UsernamePasswordToken) arg0;
        // Why: 常量放 equals 左侧，避免 token.getUsername() 为 null 时抛出 NullPointerException
        if (token == null || !name.equals(token.getUsername())) {
            return null;
        }

        return new SimpleAuthenticationInfo(name, password, getName());
    }
}

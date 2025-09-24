package com.dbsydx.yunmarket.permissiontest.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

/**
 * @Author Gods
 * @Date 2025/9/24 19:31
 * @description 为权限测试提供配置
 */

@Configuration
public class PermissionConfig {

    @Value("${security.user.username}")
    private String username;

    @Value("${security.user.password}")
    private String password;

    @Value("${security.user.role}")
    private String role;

    // 创建密码编码器
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }



    @Bean
    public UserDetailsService userDetailsService() {
        // 对密码进行编码
        String encodedPassword = passwordEncoder().encode(password);

        // 构建一个测试用户
        UserDetails user = User.builder()
                .username(username)
                .password(encodedPassword)
                .roles(role)
                .build();

        // 返回内存级用户管理器
        return new InMemoryUserDetailsManager(user);
    }


    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .authorizeHttpRequests(authorize -> authorize
                        .requestMatchers("/hello").authenticated()
                        .anyRequest().permitAll()
                )
                // 使用lambda表达式配置formLogin
                .formLogin(form -> form
                        .defaultSuccessUrl("/hello", true)
                        .failureUrl("/login?error=true")
                        .permitAll() // 允许所有用户访问登录相关的页面和接口
                );
        return http.build();
    }

}

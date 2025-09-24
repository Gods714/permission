package com.dbsydx.yunmarket.permissiontest.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @Author Gods
 * @Date 2025/9/24 19:13
 * @description  权限认证控制器
 */

@RestController
public class permissionController {

    @GetMapping("/hello")
    public String HelloWorld(){
        return "HelloWorld";
    }
}

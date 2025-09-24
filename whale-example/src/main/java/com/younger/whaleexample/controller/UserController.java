package com.younger.whaleexample.controller;

import com.younger.whaleexample.entity.UserDO;
import com.younger.whaleexample.service.UserDOService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * @ClassName: UserController
 * @Description: 用户控制器
 * @Author: Yang
 * @Date: 2025/9/21 20:01
 * @Version: 1.0
 */
@RestController("/user")
public class UserController {

    @Autowired
    private UserDOService userDOService;

    @GetMapping("/list")
    public ResponseEntity<List<UserDO>> getUserDO() {
        return ResponseEntity.ok(userDOService.list());
    }
}

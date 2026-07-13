package com.nuist.test3.impl;

import com.nuist.test3.UserService;

public class UserServiceImpl1 implements UserService {
    @Override
    public void login(String username, String password) {
        System.out.println("pc用户登录");
    }

    @Override
    public void register(String username, String password) {
        System.out.println("pc用户注册");
    }
}

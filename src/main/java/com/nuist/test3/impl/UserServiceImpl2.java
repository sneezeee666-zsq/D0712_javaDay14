package com.nuist.test3.impl;

import com.nuist.test3.UserService;

public class UserServiceImpl2 implements UserService {
    public UserServiceImpl2() {
        super();
    }

    @Override
    public void login(String username, String password) {
        System.out.println("手机登录");
    }

    @Override
    public void register(String username, String password) {
        System.out.println("手机注册");
    }
}

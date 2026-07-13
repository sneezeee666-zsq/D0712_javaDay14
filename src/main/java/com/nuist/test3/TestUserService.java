package com.nuist.test3;

import com.nuist.test3.impl.UserServiceImpl1;

import java.io.FileInputStream;
import java.lang.reflect.Method;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Properties;



public class TestUserService {
    //(配置由于实现)
    //在不修改代码的情况下，改变创建的对象 改变调用的方法
    public static void main(String[] args) throws  Exception{
        //1.从配置文件中去读取类的路径
        Properties p = new Properties();
        //2.让p对象加载配置文件
        p.load(Files.newInputStream(Paths.get("D:\\software\\idea_workspace\\D0712_javaDay14\\src\\main\\java\\com\\nuist\\test3\\user.properties")));
        //3.读取完以后 会以=作为边界 =左边的部分视为key =右边部分视为value
        String className = (String) p.get("className");
        //4.获取该类的反射对象
        Class userServiceClass = Class.forName(className);
        //5.根据反射对象获取对象
        UserService userService = (UserService) userServiceClass.getConstructor().newInstance();
        //6.获取方法的反射对象
        String methodName = (String) p.get("methodName");
        Method method = userServiceClass.getMethod(methodName, String.class, String.class);
        //7.调用方法
        method.invoke(userService, "张三", "123456");


        userService.register("张三", "123456");
        userService.login("张三", "123456");
    }
}

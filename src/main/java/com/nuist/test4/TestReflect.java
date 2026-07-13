package com.nuist.test4;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;

public class TestReflect {
    public static void main(String[] args) throws  Exception{
        Class singletonClass = Class.forName("com.nuist.test4.SingleTon");
        //获取私有构造方法
//        Constructor constructor = singletonClass.getDeclaredConstructor();
//        constructor.setAccessible(true);
//        SingleTon st1 = (SingleTon) constructor.newInstance();
//        SingleTon st2 = (SingleTon) constructor.newInstance();
        // 反射会破坏单例模式 以及其他的代码安全问题
        // 并且大量使用反射会一定程度影响性能

        //获取单例的静态成员变量
        Field field = singletonClass.getDeclaredField("instance");
        field.setAccessible(true);
        SingleTonSon singleTonSon = new SingleTonSon();
        field.set(null,singleTonSon);
        //假设单例模式的构造方法私有 并且我们通过反射的方式强行修改了
        //instance的变量指向 让其指向子类对象
        //其他用户通过单例模式的getInstance()方法获取对象所调用的run方法
        //就不是单例模式的run方法了
        SingleTon.getInstance().run();
    }
}

package com.nuist.test1;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public class Test {
    // 反射
    // 方法作为参数
    public void test(Method method) throws InvocationTargetException, IllegalAccessException {
        method.invoke(this,null);
    }
    public void show() {
        System.out.println("show(666)");
    }
    public static void main(String[] args) throws NoSuchMethodException, InvocationTargetException, IllegalAccessException {
        Test t = new Test();
        Class clazz = t.getClass();
        Method method = clazz.getMethod("show");
        t.test(method);

        //配置优于实现
        //希望在代码能够不重新编译的情况下 能够基于配置文件修改代码的功能和运行结果
        //约定优于配置


        //万物皆对象（反射把原本不能做对象的东西变成对象）
        //Class 类的反射对象 所有反射对象的父类
        //Method 方法的反射对象
        //Constructor 构造器的反射对象
        //Field 属性的反射对象

    }

}
























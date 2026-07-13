package com.nuist.test6;


import java.lang.annotation.Annotation;

//注解
public class Test {
    //注解类似代码和注释的结合
    //注解的本质是标签
    //注解应用在哪里？
    //如果要获取对应的注解实例，需要获取对应的反射对象

    //注解有3种类型
    //1.元注解 用来注解注解的注解
    //2.JDK内置注解
    //@Override 被该注解修饰的方法 一定重写了父类的方法
    //@SuppressWarnings("all")  抑制警告
    //3.自定义注解（包括了我们自己写的和所有的第三方注解）

    public static void main(String[] args) {
        Class fridgeClass = Fridge.class;
        //根据反射对象获取对应的注解实例
        Annotation ann = fridgeClass.getAnnotation(Note.class);
        //提取对象中所包含的属性
        String to = ((Note)ann).to();
        String tips = ((Note)ann).tips();
        System.out.println(to);
        System.out.println(tips);
    }

}





















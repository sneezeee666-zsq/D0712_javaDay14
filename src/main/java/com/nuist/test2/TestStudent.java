package com.nuist.test2;

import java.lang.reflect.Constructor;

import java.lang.reflect.Field;
import java.lang.reflect.Method;

public class TestStudent {
    public static void main(String[] args) throws Exception {
        //1. 获取Student的Class反射对象
        Class c = Student.class;
        //2. 获取Student的构造方法的反射对象
        Constructor<Student> c1 = c.getConstructor();
        //3. 借助构造方法的反射对象完成对象的创建
        Student s1 = c1.newInstance();
        // 可以借助成员变量的setter方法给成员变量赋值(需要提供参数的反射对象)
        Method setNameMethod = c.getMethod("setName", String.class);
        Method setAgeMethod = c.getMethod("setAge", Integer.class);
        //借助setter方法完成对象赋值
        setNameMethod.invoke(s1, "李四");
        setAgeMethod.invoke(s1, 20);
        System.out.println(s1);
        //4.获取带参构造方法的反射对象
        //要获取有参构造方法的反射对象，必须指定参数的类型
        //声明参数的时候，必须使用参数类型对应的反射对象
        Constructor<Student> c2 = c.getConstructor(String.class, Integer.class);
        Student s2 = c2.newInstance("张三", 18);
        System.out.println(s2);

        //filedName是成员变量类的反射对象
        Field fieldName = c.getField("name");
        fieldName.set(s2, "王五");
        //在获取非public修饰的成员变量所对应的反射对象的时候，必须使用getDeclaredField方法
        //否则无法获取
        Field fieldAge = c.getDeclaredField("age");
        //还要设置权限为True
        fieldAge.setAccessible(true);
        fieldAge.set(s2, 19);

        System.out.println(s2);

        Field[] fields = c.getDeclaredFields();
        // 通过类对象获取当前类的所有成员变量的对应的反射对象
        for (Field field : fields) {
            System.out.println(field);
        }
        //public java.lang.String com.nuist.test2.Student.name
        //private java.lang.Integer com.nuist.test2.Student.age
    }
}












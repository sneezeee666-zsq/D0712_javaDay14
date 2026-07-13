package com.nuist.test1;

public class Test1 {
    String name;
    static {
        System.out.println("静态代码块");
    }
    {
        System.out.println("非静态代码块");
    }
    public Test1() {
        System.out.println("无参构造方法");
    }
    public Test1(String  name) {
        System.out.println("带参构造方法");
        this.name = name;
    }
    public static void main(String[] args) throws ClassNotFoundException {
        //类的反射对象获取方法有三种
        //1.通过 类名.class 直接获取
        Class c1 = Test1.class;
        //2.通过这个类本身的对象来获取类的反射对象
        Class c2 = new Test1().getClass();
        //3.通过类的完整路径来获取类的反射对象
        Class c3 = Class.forName("com.nuist.test1.Test1");
        //再一次jvm的运行期间内 每一个类的反射对象有且只有一个
        System.out.println(c1 == c2);
        //true
        System.out.println(c1 == c3);
        //true
    }
}

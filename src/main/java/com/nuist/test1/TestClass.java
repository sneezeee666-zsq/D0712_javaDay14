package com.nuist.test1;

public class TestClass {
    public synchronized static void run(){
        // 静态方法的运行不需要对象 所有同步对象不可能为this
        // 而是当前类的反射对象 该对象全局只有一个
    }
    public static void main(String[] args) throws ClassNotFoundException {
        //类的反射对象获取方法有三种
        //1.通过 类名.class 直接获取
        //（通过.class方法获取类的反射对象时，该类的静态代码块都不会执行）
        Class c1 = Test1.class;
        //2.通过这个类本身的对象来获取类的反射对象
        Class c2 = new Test1().getClass();
        //3.通过类的完整路径来获取类的反射对象
        //（通过该方式会加载类的静态代码块）
        Class c3 = Class.forName("com.nuist.test1.Test1");
        //再一次jvm的运行期间内 每一个类的反射对象有且只有一个
        System.out.println(c1 == c2);
        //true
        System.out.println(c1 == c3);
        //true
    }
}

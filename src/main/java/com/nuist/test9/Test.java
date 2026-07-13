package com.nuist.test9;


//目前学的第四种设计模式
//代理模式  spring AOP/mybatis
//静态代理 动态代理  （jdk动态代理）

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

public class Test {
    public static void main(String[] args) {
        //静态代理的实现
        //定义房东
        //静态代理可以让代理对象在被代理对象原有的基础上，进行功能增强（方法拓展）；
        //也可以让方法按照指定的方式和顺序去执行 在这个过程中
        //被代理对象不知道代理对象的存在 本身也不会修改
//        Rent landLord = new LandLord();
//        Rent intermediary = new Intermediary(landLord);
//        intermediary.rentSth();
        //问题：在于代理类需要提前编写好，不够灵活
        //动态代理在功能上与静态代理几乎一致，解决了静态代理不够灵活的缺点



        //动态代理（抽象，听不懂）
        //ClassLoader 类加载器 一般来说使用默认的类加载器对象即可
        //第二个参数表示当前生成的代理类所需要代理的目标接口
        //第三个参数表示行为处理器 用来表示代理类真正需要执行的业务逻辑
        Rent rent = (Rent) Proxy.newProxyInstance
                (ClassLoader.getSystemClassLoader(),
                        new Class[]{Rent.class},
                        new InvocationHandler() {
                            Rent rent = new LandLord();
                            //proxy：代理对象自己 proxy代表当前对象自己 你使用proxy参数所调用的任意方法
                             //最终都是调用invoke方法 会出现死递归情况
                            //method：因为不管调用代理类对象的任意方法 最终都会调用invoke方法
                            //所以需要借助这个Method对象来识别真实调用的方法是哪一个
                            //args 所执行方法所对应的参数
                            //返回值：被代理对象的方法的返回值
                            @Override
                            public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
                                //为避免死递归情况，不要调用proxy的任意方法
                                String methodName = method.getName();
                                if ("rentSth".equals(methodName)) {
                                    method.invoke(rent);
                                    System.out.println("中介收取中介费");
                                    return null;
                                }
                                return null;
                            }
                        });
        rent.rentSth();
        //$Proxy0 已经放在当前包里

        //上面讲的是jdk动态代理
        //jdk动态代理，使用java自带的Proxy类
        //本质是动态生成的代理类和被代理类有共同的父接口
        //cglib 动态代理需要引入第三方包
        //本质是被代理类的子类通过子类的方法拓展实现代理
    }
}

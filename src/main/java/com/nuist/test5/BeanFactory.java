package com.nuist.test5;

import java.io.FileInputStream;
import java.util.Properties;

public class BeanFactory {
    public static<T> T getBean() throws Exception {
        //1 创建properties对象
        Properties p = new Properties();
        //2 加载配置文件
        p.load((new FileInputStream("D:\\software\\idea_workspace\\D0712_javaDay14\\src\\main\\resources\\calculate.properties")));
        //3 获取类路径
        String className = p.getProperty("className");
        //4 利用类路径创建Calculate对象
        return (T) Class.forName(className).getConstructor().newInstance();
    }

    //通过传入的Class类型参数创建任意类型对象
    public static<T> T getBean(Class<T> clazz) throws Exception {
        return clazz.getDeclaredConstructor().newInstance();
    }
}

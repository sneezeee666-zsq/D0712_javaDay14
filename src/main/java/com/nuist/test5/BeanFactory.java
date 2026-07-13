package com.nuist.test5;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.Properties;

public class CalculateBeanFactory {
    public static Calculate getCalculate() throws Exception {
        //1 创建properties对象
        Properties p = new Properties();
        //2 加载配置文件
        p.load((new FileInputStream("D:\\software\\idea_workspace\\D0712_javaDay14\\src\\main\\resources\\calculate.properties")));
        //3 获取类路径
        String className = p.getProperty("className");
        //4 利用类路径创建Calculate对象
        return (Calculate) Class.forName(className).newInstance();
    }
}

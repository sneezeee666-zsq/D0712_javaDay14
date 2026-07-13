package com.nuist.test8;

import java.lang.reflect.Field;
import java.math.BigDecimal;


@Table(tableName = "product")
public class Product {
    @Id(autoIncrement = true)
    private Integer id;
    @Column(size = 255)
    private String name;
    @Column
    private BigDecimal price;

    //任务：需求
    //编写一个工具类 可以根据当前Product类上的自定义注解
    //提取注解属性值 并且自动生成一个该表的建表DDL语句

    //要用到的方法
//    Class
    //getDeclaredFields() 获取当前类对象所声明的所有成员变量对应的反射对象
    //getAnnotation() 获取当前成员变量所声明的注解对象


//    Field 里的
    //setAccessible ，getName()方法  getType()
}

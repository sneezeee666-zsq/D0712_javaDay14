package com.nuist.test10;

import com.nuist.test8.DDLGenerator;


//被代理的类
public class MySQLGenerator implements SQLGenerator{
    @Override
    public String generateSQL(Class<?> clazz) {
        return DDLGenerator.generateDDL(clazz);
    }
}

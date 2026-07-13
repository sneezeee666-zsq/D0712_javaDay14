package com.nuist.test10;


//代理类
public class MySQLGeneratorProxy implements SQLGenerator{

    //得先引入被代理类
    private SQLGenerator sqlGenerator;
    public MySQLGeneratorProxy(SQLGenerator sqlGenerator){
        this.sqlGenerator = sqlGenerator;
    }

    @Override
    public String generateSQL(Class<?> clazz) {
        System.out.println("我是代理人，开始生成SQL。。。");
        String sql = sqlGenerator.generateSQL(clazz);
        System.out.println("我是代理人，生成SQL结束");
        System.out.println("代理类返回的SQL是：");
        return sql;
    }
}

package com.nuist.test10;

import com.nuist.test8.Product;

public class Test {
    public static void main(String[] args) {
        SQLGenerator sqlGenerator = new MySQLGeneratorProxy(new MySQLGenerator());
        System.out.println(sqlGenerator.generateSQL(Product.class));
    }
}

package com.nuist.test7;

import java.sql.Connection;
import java.sql.DriverManager;

@DBConfig(url = "jdbc:mysql://localhost:3306/nuist?characterEncoding=utf-8&useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true",
        username = "root",
        password = "123456")
public class DBUtil {
    private static String url;
    private static String username;
    private static String password;
    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
        DBConfig dbConfig = DBUtil.class.getAnnotation(DBConfig.class);
        url = dbConfig.url();
        username = dbConfig.username();
        password = dbConfig.password();
    }
    public static Connection getConnection() throws Exception {
        return DriverManager.getConnection(url, username, password);
    }
}

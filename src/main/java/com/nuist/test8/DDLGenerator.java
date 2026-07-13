package com.nuist.test8;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class DDLGenerator {

    /**
     * 根据实体类的注解生成 MySQL 建表 DDL 语句。
     *
     * @param clazz 带有 @Table、@Id、@Column 注解的实体类
     * @return 建表 SQL 字符串
     */
    public static String generateDDL(Class<?> clazz) {
        // 1. 检查 @Table 注解
        Table tableAnno = clazz.getAnnotation(Table.class);
        if (tableAnno == null) {
            return null;  // 或抛出异常
        }

        String tableName = tableAnno.tableName();
        String engine = tableAnno.engine();
        String charset = tableAnno.charset();

        // 2. 获取所有字段
        Field[] fields = clazz.getDeclaredFields();

        // 3. 拼接 CREATE TABLE 语句
        //先创建好最终要输出的ddl语句，拼接一下表名
        StringBuilder ddl = new StringBuilder();
        ddl.append("CREATE TABLE IF NOT EXISTS ").append(tableName).append(" (\n");

        // 4. 遍历字段，生成列定义
        for (Field field : fields) {

            String columnName = field.getName();
            Id idAnno = field.getAnnotation(Id.class);
            Column colAnno = field.getAnnotation(Column.class);

            int size = (colAnno != null) ? colAnno.size() : -1;
            String sqlType = javaTypeToMySqlType(field, size);

            StringBuilder def = new StringBuilder();
            def.append("    ").append(columnName).append("  ").append(sqlType);
            def.append("  NOT NULL");

            //是不是主键？
            if (idAnno != null) {
                def.append("  PRIMARY KEY");
                //判断是否自增
                if (idAnno.autoIncrement()) {
                    def.append("  AUTO_INCREMENT");
                }
            }

            //拼接到ddl里
            ddl.append(def).append(",\n");


        }

        // 5. 拼接所有列定义
        ddl.append("\n) ENGINE=").append(engine);
        ddl.append(" DEFAULT CHARSET=").append(charset);
        ddl.append(";");

        return ddl.toString();
    }

    /**
     * 辅助方法：
     * 将 Java 字段类型映射为 MySQL 列类型。
     */
    private static String javaTypeToMySqlType(Field field, int size) {
        //gettype（）获取field的 类型
        Class<?> type = field.getType();
        if (type == Integer.class || type == int.class) {
            return "INT";
        } else if (type == Long.class || type == long.class) {
            return "BIGINT";
        } else if (type == String.class) {
            int len = size > 0 ? size : 255;  // 默认 255
            return "VARCHAR(" + len + ")";
        } else if (type == BigDecimal.class) {
            return "DECIMAL";
        } else if (type == Boolean.class || type == boolean.class) {
            return "TINYINT(1)";
        }else if (type == java.util.Date.class) {
            return "DATETIME";
        } else {
            throw new IllegalArgumentException("Unsupported Java type: " + type);
        }
    }
}
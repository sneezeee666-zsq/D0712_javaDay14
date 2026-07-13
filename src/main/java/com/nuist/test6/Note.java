package com.nuist.test6;


import java.lang.annotation.*;


@Target(ElementType.TYPE)// 注解作用在类上
@Retention(RetentionPolicy.RUNTIME)// 注解保留在运行时
@Inherited // 注解可被继承
@Documented // 注解可被javadoc生成文档  (后续不会使用 javadoc 而是 knife 工具)
public @interface Note {
    String to() default "SNZ";
    String tips() default "尼尔多龙马";
}

package com.nuist.test7;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

//如果希望能够从注解中提取注解的属性值
//元注解@Retention必须设定属性为RetentionPolicy.RUNTIME
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
public @interface DBConfig {
    String url();
    String username();
    String password();
}

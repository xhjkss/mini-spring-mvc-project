package com.xhj.springmvc.framework.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * @Cookie
 *
 * @author XJks
 * @description Cookie注解
 */
@Target({ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
public @interface Cookie {


    // 获取cookie中的值
    String value() default "";

    boolean require() default false;
}

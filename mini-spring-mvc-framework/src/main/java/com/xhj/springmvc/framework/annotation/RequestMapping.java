package com.xhj.springmvc.framework.annotation;

import com.xhj.springmvc.framework.constant.RequestMethod;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * @RequestMapping
 *
 * @author XJks
 * @description 请求映射注解
 */

@Target({ElementType.METHOD, ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
public @interface RequestMapping {


    // 具体路径
    String value() default "";

    // 具体请求
    RequestMethod[] requestMethod() default {};
}

package com.xhj.springmvc.framework.annotation;

import com.xhj.springmvc.framework.constant.RequestMethod;
import org.springframework.core.annotation.AliasFor;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * @DeleteMapping
 *
 * @author XJks
 * @description Delete请求映射注解
 */

@Target({ElementType.METHOD, ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
@RequestMapping(requestMethod = RequestMethod.DELETE)
public @interface DeleteMapping {

    // TODO:@AliasFor注解支持注解继承，允许子注解继承父注解的属性，这里是该注解继承@RequestMapping注解的属性
    @AliasFor(annotation = RequestMapping.class)
    String value() default "";
}
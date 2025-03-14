package com.xhj.springmvc.framework.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;


/**
 * @ConvertType
 *
 * @author XJks
 * @description 自定义类型转换方法的注解
 */
@Target({ElementType.METHOD})
@Retention(RetentionPolicy.RUNTIME)
public @interface ConvertType {

    /**
     * 标注需要转换的类型
     *
     * @return
     */
    Class value();
}

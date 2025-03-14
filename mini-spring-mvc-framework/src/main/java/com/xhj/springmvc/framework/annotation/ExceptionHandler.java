package com.xhj.springmvc.framework.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * @ExceptionHandler
 *
 * @author XJks
 * @description 标注异常处理器的异常处理方法
 */
@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
public @interface ExceptionHandler {
    /**
     * 标注能够处理的异常类型
     *
     * @return
     */
    Class<? extends Throwable> value();
}

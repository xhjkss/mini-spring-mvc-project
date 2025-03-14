package com.xhj.springmvc.framework.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * @RestControllerAdvice
 *
 * @author XJks
 * @description 标注全局异常处理器，并处理@ResponseBody注解的返回结果
 */

@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@ResponseBody
@ControllerAdvice
public @interface RestControllerAdvice {
}

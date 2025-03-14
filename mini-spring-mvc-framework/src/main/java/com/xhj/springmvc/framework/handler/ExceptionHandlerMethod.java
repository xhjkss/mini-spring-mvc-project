package com.xhj.springmvc.framework.handler;

import java.lang.reflect.Method;

/**
 * ExceptionHandlerMethod
 *
 * @author XJks
 * @description 包装后的异常处理方法
 */
public class ExceptionHandlerMethod extends HandlerMethod {
    public ExceptionHandlerMethod(Object bean, Method method) {
        super(bean, method);
    }
}

package com.xhj.springmvc.framework.handler.returnvalue;

import com.xhj.springmvc.framework.support.ServletWebRequest;

import java.lang.reflect.Method;

/**
 * HandlerMethodReturnValueHandler
 *
 * @author XJks
 * @description 处理返回值的处理器接口
 */

public interface HandlerMethodReturnValueHandler {


    /**
     * 判断是否支持某个方法的返回值
     *
     * @param method
     * @return
     */
    boolean supportsReturnType(Method method);

    /**
     * 处理返回值
     *
     * @param returnValue
     * @param servletWebRequest
     * @throws Exception
     */
    void handleReturnValue(Object returnValue, ServletWebRequest servletWebRequest) throws Exception;
}

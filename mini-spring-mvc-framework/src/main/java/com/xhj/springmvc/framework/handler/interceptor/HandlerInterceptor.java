package com.xhj.springmvc.framework.handler.interceptor;


import com.xhj.springmvc.framework.handler.HandlerMethod;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * HandlerInterceptor
 *
 * @author XJks
 * @description 拦截器
 */
public interface HandlerInterceptor {

    /**
     * 请求前置处理
     *
     * @param request
     * @param response
     * @return true表示继续流程，false表示中断
     */
    default boolean preHandle(HttpServletRequest request, HttpServletResponse response) {
        return true;
    }

    /**
     * 请求后置处理
     *
     * @param request
     * @param response
     */
    default void postHandle(HttpServletRequest request, HttpServletResponse response) {
    }

    /**
     * 请求完成后处理
     *
     * @param request
     * @param response
     * @param handlerMethod
     * @param ex
     */
    default void afterCompletion(HttpServletRequest request, HttpServletResponse response, HandlerMethod handlerMethod, Exception ex) {
    }
}

package com.xhj.webbackend.interceptor;

import com.xhj.springmvc.framework.handler.HandlerMethod;
import com.xhj.springmvc.framework.handler.interceptor.HandlerInterceptor;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * CustomHandlerInterceptor
 *
 * @author XJks
 * @description 自定义拦截器
 */

public class CustomHandlerInterceptor implements HandlerInterceptor {
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response) {
        System.out.println("自定义拦截器前置执行");
        return true;
    }

    @Override
    public void postHandle(HttpServletRequest request, HttpServletResponse response) {
        System.out.println("自定义拦截器后置执行");
    }

    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, HandlerMethod handlerMethod, Exception ex) {
        System.out.println("自定义拦截器完成请求后执行");
    }
}

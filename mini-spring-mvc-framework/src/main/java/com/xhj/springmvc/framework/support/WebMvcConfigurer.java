package com.xhj.springmvc.framework.support;


import com.xhj.springmvc.framework.handler.interceptor.InterceptorRegistry;

/**
 * WebMvcConfigurer
 *
 * @author XJks
 * @description 定义拓展点规范,供子类实现,可添加拦截器
 */
public interface WebMvcConfigurer {

    /**
     * 通过InterceptorRegistry添加拦截器相关信息
     *
     * @param registry
     */
    default void initInterceptorRegistryForAddInterceptors(InterceptorRegistry registry){}
}


package com.xhj.springmvc.framework.support;

import com.xhj.springmvc.framework.handler.adapter.HandlerMethodAdapter;
import com.xhj.springmvc.framework.handler.adapter.RequestMappingHandlerMethodAdapter;
import com.xhj.springmvc.framework.handler.exception.DefaultHandlerExceptionResolver;
import com.xhj.springmvc.framework.handler.exception.ExceptionHandlerExceptionResolver;
import com.xhj.springmvc.framework.handler.exception.HandlerExceptionResolver;
import com.xhj.springmvc.framework.handler.interceptor.HandlerInterceptor;
import com.xhj.springmvc.framework.handler.interceptor.InterceptorRegistry;
import com.xhj.springmvc.framework.handler.interceptor.MappedInterceptor;
import com.xhj.springmvc.framework.handler.mapping.HandlerMapping;
import com.xhj.springmvc.framework.handler.mapping.RequestMappingHandlerMapping;
import org.springframework.context.annotation.Bean;

import java.util.List;

/**
 * WebMvcConfigurationSupport
 *
 * @author XJks
 * @description 初始化组件，并且留拓展点给子类
 */
public abstract class WebMvcConfigurationSupport {

    // 初始化组件
    @Bean
    public HandlerMapping handlerMapping() {
        final RequestMappingHandlerMapping requestMappingHandlerMapping = new RequestMappingHandlerMapping();
        requestMappingHandlerMapping.setOrder(0);

        // TODO:通过 InterceptorRegistry 获取 HandlerInterceptor
        final InterceptorRegistry registry = new InterceptorRegistry();
        initInterceptorRegistryForGetInterceptors(registry);

        // 获取并添加拦截器
        final List<MappedInterceptor> interceptors = registry.getInterceptors();
        requestMappingHandlerMapping.addHandlerInterceptors(interceptors);
        return requestMappingHandlerMapping;
    }

    protected abstract void initInterceptorRegistryForGetInterceptors(InterceptorRegistry registry);

    @Bean
    public HandlerMethodAdapter handlerMethodAdapter() {
        final RequestMappingHandlerMethodAdapter requestMappingHandlerMethodAdapter = new RequestMappingHandlerMethodAdapter();
        requestMappingHandlerMethodAdapter.setOrder(0);
        return requestMappingHandlerMethodAdapter;
    }

    @Bean
    public HandlerExceptionResolver defaultHandlerExceptionResolver() {
        final DefaultHandlerExceptionResolver defaultHandlerExceptionResolver = new DefaultHandlerExceptionResolver();
        defaultHandlerExceptionResolver.setOrder(1);
        return defaultHandlerExceptionResolver;
    }

    @Bean
    public HandlerExceptionResolver exceptionHandlerExceptionResolver() {
        final ExceptionHandlerExceptionResolver exceptionHandlerExceptionResolver = new ExceptionHandlerExceptionResolver();
        exceptionHandlerExceptionResolver.setOrder(0);
        return exceptionHandlerExceptionResolver;
    }
}


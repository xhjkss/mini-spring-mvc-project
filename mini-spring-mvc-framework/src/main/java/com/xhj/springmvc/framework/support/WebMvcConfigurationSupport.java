package com.xhj.springmvc.framework.support;

import com.xhj.springmvc.framework.handler.adapter.HandlerMethodAdapter;
import com.xhj.springmvc.framework.handler.adapter.RequestMappingHandlerMethodAdapter;
import com.xhj.springmvc.framework.handler.exception.DefaultHandlerExceptionResolver;
import com.xhj.springmvc.framework.handler.exception.ExceptionHandlerExceptionResolver;
import com.xhj.springmvc.framework.handler.exception.HandlerExceptionResolver;
import com.xhj.springmvc.framework.handler.mapping.HandlerMapping;
import com.xhj.springmvc.framework.handler.mapping.RequestMappingHandlerMapping;
import org.springframework.context.annotation.Bean;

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
        return requestMappingHandlerMapping;
    }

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


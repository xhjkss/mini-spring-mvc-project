package com.xhj.webbackend.config;

import com.xhj.springmvc.framework.handler.interceptor.InterceptorRegistration;
import com.xhj.springmvc.framework.handler.interceptor.InterceptorRegistry;
import com.xhj.springmvc.framework.handler.interceptor.MappedInterceptor;
import com.xhj.springmvc.framework.support.WebMvcConfigurer;
import com.xhj.webbackend.interceptor.CustomHandlerInterceptor;
import org.springframework.stereotype.Component;

/**
 * WebMvcConfig
 *
 * @author XJks
 * @description 配置Mvc相关组件，可配置拦截器
 */

@Component
public class WebMvcConfig implements WebMvcConfigurer {

    @Override
    public void initInterceptorRegistryForAddInterceptors(InterceptorRegistry registry) {
        InterceptorRegistration interceptorRegistration = new InterceptorRegistration();
        interceptorRegistration.setInterceptor(new CustomHandlerInterceptor());
        interceptorRegistration.addIncludePatterns("/test/interceptor/IncludePatterns/**");
        interceptorRegistration.addExcludePatterns("/test/interceptor/ExcludePatterns/**");
        registry.addInterceptorRegistration(interceptorRegistration);
    }
}

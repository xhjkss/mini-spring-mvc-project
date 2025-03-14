package com.xhj.springmvc.framework.handler.interceptor;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * InterceptorRegistry
 *
 * @author XJks
 * @description 拦截器注册表
 */
public class InterceptorRegistry {

    private List<InterceptorRegistration> interceptorRegistrations = new ArrayList<>();

    public void addInterceptor(HandlerInterceptor interceptor) {
        final InterceptorRegistration interceptorRegistration = new InterceptorRegistration();
        interceptorRegistration.setInterceptor(interceptor);
        interceptorRegistrations.add(interceptorRegistration);
    }

    public void addInterceptorRegistration(InterceptorRegistration interceptorRegistration) {
        interceptorRegistrations.add(interceptorRegistration);
    }


    // 转换成路径映射匹配的拦截器
    public List<MappedInterceptor> getInterceptors() {
        final List<MappedInterceptor> mappedInterceptorList = this.interceptorRegistrations.stream().map(MappedInterceptor::new).collect(Collectors.toList());
        return mappedInterceptorList;
    }
}

package com.xhj.springmvc.framework.handler.interceptor;

import java.util.*;
import java.util.ArrayList;
import java.util.Arrays;

/**
 * InterceptorRegistration
 *
 * @author XJks
 * @description 封装的拦截器信息
 */
public class InterceptorRegistration {
    // 拦截器
    private HandlerInterceptor interceptor;

    // 拦截路径
    private List<String> includePatterns = new ArrayList<>();

    // 排除路径
    private List<String> excludePatterns = new ArrayList<>();

    public HandlerInterceptor getInterceptor() {
        return interceptor;
    }

    public List<String> getExcludePatterns() {
        return excludePatterns;
    }

    public List<String> getIncludePatterns() {
        return includePatterns;
    }

    public void setInterceptor(HandlerInterceptor interceptor) {
        this.interceptor = interceptor;
    }

    public void addIncludePatterns(String... path) {
        this.includePatterns.addAll(Arrays.asList(path));
    }

    public void addExcludePatterns(String... path) {
        this.excludePatterns.addAll(Arrays.asList(path));
    }
}
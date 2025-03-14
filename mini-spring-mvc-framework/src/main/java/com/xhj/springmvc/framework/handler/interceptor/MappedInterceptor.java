package com.xhj.springmvc.framework.handler.interceptor;

import com.xhj.springmvc.framework.handler.HandlerMethod;
import org.springframework.util.AntPathMatcher;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * MappedInterceptor
 *
 * @author XJks
 * @description 封装拦截路径等信息的拦截器
 */
public class MappedInterceptor implements HandlerInterceptor {
    // 拦截器
    private HandlerInterceptor interceptor;

    // 拦截路径
    private List<String> includePatterns = new ArrayList<>();

    // 排除路径
    private List<String> excludePatterns = new ArrayList<>();

    // TODO:使用工具类进行路径匹配
    private final AntPathMatcher antPathMatcher = new AntPathMatcher();

    // 路径匹配
    public boolean match(String path) {
        // 排除了，则不加入
        for (String excludePattern : this.excludePatterns) {
            if (antPathMatcher.match(excludePattern, path)) {
                return false;
            }
        }

        // 如果匹配上则加入
        for (String includePattern : this.includePatterns) {
            if (antPathMatcher.match(includePattern, path)) {
                return true;
            }
        }
        return false;
    }

    public MappedInterceptor() {

    }

    public MappedInterceptor(InterceptorRegistration interceptorRegistration) {
        this.interceptor = interceptorRegistration.getInterceptor();
        this.includePatterns = interceptorRegistration.getIncludePatterns();
        this.excludePatterns = interceptorRegistration.getExcludePatterns();
    }

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response) {
        return interceptor.preHandle(request, response);
    }

    @Override
    public void postHandle(HttpServletRequest request, HttpServletResponse response) {
        interceptor.postHandle(request, response);
    }

    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, HandlerMethod handlerMethod, Exception ex) {
        interceptor.afterCompletion(request, response, handlerMethod, ex);
    }

    public MappedInterceptor setInterceptor(HandlerInterceptor interceptor) {
        this.interceptor = interceptor;
        return this;
    }

    public MappedInterceptor addIncludePatterns(String... patterns) {
        this.includePatterns.addAll(Arrays.asList(patterns));
        return this;
    }

    public MappedInterceptor addExcludePatterns(String... patterns) {
        this.excludePatterns.addAll(Arrays.asList(patterns));
        return this;
    }
}

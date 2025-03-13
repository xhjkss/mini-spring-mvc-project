package com.xhj.springmvc.framework.handler.argument;

import com.xhj.springmvc.framework.convert.CompositeConvert;
import com.xhj.springmvc.framework.handler.HandlerMethod;
import com.xhj.springmvc.framework.support.ServletWebRequest;
import org.springframework.core.MethodParameter;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * CompositeHandlerMethodArgumentResolver
 *
 * @author XJks
 * @description 组合的参数解析器
 */

public class CompositeHandlerMethodArgumentResolver implements HandlerMethodArgumentResolver {

    final List<HandlerMethodArgumentResolver> resolvers = new ArrayList<>();

    Map<MethodParameter, HandlerMethodArgumentResolver> argumentResolverCache = new HashMap<>();

    @Override
    public boolean supportsParameter(MethodParameter parameter) {
        for (HandlerMethodArgumentResolver resolver : this.resolvers) {
            if (resolver.supportsParameter(parameter)) {
                argumentResolverCache.put(parameter, resolver);
                return true;
            }
        }
        // 返回false,说明我们没有参数解析器可以应对当前请求携带数据的场景
        return false;
    }

    @Override
    public Object resolveArgument(MethodParameter parameter, HandlerMethod handlerMethod, ServletWebRequest servletWebRequest, CompositeConvert convertComposite) throws Exception {
        // 1.获取对应的参数解析器
        final HandlerMethodArgumentResolver resolverArgument = getResolverArgument(parameter);
        return resolverArgument.resolveArgument(parameter, handlerMethod, servletWebRequest, convertComposite);
    }

    protected HandlerMethodArgumentResolver getResolverArgument(MethodParameter parameter) {
        return argumentResolverCache.get(parameter);
    }

    public void addResolvers(List<HandlerMethodArgumentResolver> resolvers) {
        this.resolvers.addAll(resolvers);
    }
}
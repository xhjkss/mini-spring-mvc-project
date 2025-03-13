package com.xhj.springmvc.framework.handler.argument;

import com.xhj.springmvc.framework.annotation.RequestHeader;
import com.xhj.springmvc.framework.convert.CompositeConvert;
import com.xhj.springmvc.framework.handler.HandlerMethod;
import com.xhj.springmvc.framework.support.ServletWebRequest;
import org.springframework.core.MethodParameter;

import javax.servlet.http.HttpServletRequest;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Map;

/**
 * RequestHeaderMapMethodArgumentResolver
 *
 * @author XJks
 * @description 获取所有请求头中的内容，封装成Map
 */

public class RequestHeaderMapMethodArgumentResolver implements HandlerMethodArgumentResolver {
    @Override
    public boolean supportsParameter(MethodParameter parameter) {
        return parameter.hasParameterAnnotation(RequestHeader.class) && parameter.getParameterType() == Map.class;
    }

    @Override
    public Object resolveArgument(MethodParameter parameter, HandlerMethod handlerMethod, ServletWebRequest servletWebRequest, CompositeConvert compositeConvert) throws Exception {
        final HttpServletRequest request = servletWebRequest.getRequest();
        final Enumeration<String> headerNames = request.getHeaderNames();
        Map<String, String> resultMap = new HashMap<>();
        while (headerNames.hasMoreElements()) {
            final String key = headerNames.nextElement();
            final String value = request.getHeader(key);
            resultMap.put(key, value);
        }
        return resultMap;
    }
}
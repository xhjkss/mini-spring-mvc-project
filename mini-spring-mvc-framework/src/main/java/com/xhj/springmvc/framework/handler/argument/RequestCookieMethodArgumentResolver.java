package com.xhj.springmvc.framework.handler.argument;

import com.xhj.springmvc.framework.annotation.Cookie;
import com.xhj.springmvc.framework.convert.CompositeConvert;
import com.xhj.springmvc.framework.exception.NotFoundException;
import com.xhj.springmvc.framework.handler.HandlerMethod;
import com.xhj.springmvc.framework.support.ServletWebRequest;
import org.springframework.core.MethodParameter;

import javax.servlet.http.HttpServletRequest;

/**
 * RequestCookieMethodArgumentResolver
 *
 * @author XJks
 * @description 解析cookie当中的参数
 */

public class RequestCookieMethodArgumentResolver implements HandlerMethodArgumentResolver {
    @Override
    public boolean supportsParameter(MethodParameter parameter) {
        return parameter.hasParameterAnnotation(Cookie.class);
    }

    @Override
    public Object resolveArgument(MethodParameter parameter, HandlerMethod handlerMethod, ServletWebRequest servletWebRequest, CompositeConvert compositeConvert) throws Exception {
        final Cookie parameterAnnotation = parameter.getParameterAnnotation(Cookie.class);
        String name = "";
        name = parameterAnnotation.value().equals("") ? parameter.getParameterName() : parameterAnnotation.value();
        final HttpServletRequest request = servletWebRequest.getRequest();

        // 获取所有cookie，遍历取值
        final javax.servlet.http.Cookie[] cookies = request.getCookies();
        for (javax.servlet.http.Cookie cookie : cookies) {
            if (cookie.getName().equals(name)) {
                return compositeConvert.convert(handlerMethod, parameter.getParameterType(), cookie.getValue());
            }
        }

        if (parameterAnnotation.require()) {
            throw new NotFoundException(handlerMethod.getPath() + "cookie没有携带: " + name);
        }
        return null;
    }
}

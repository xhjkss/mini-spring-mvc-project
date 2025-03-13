package com.xhj.springmvc.framework.handler.argument;

import com.xhj.springmvc.framework.annotation.RequestHeader;
import com.xhj.springmvc.framework.convert.CompositeConvert;
import com.xhj.springmvc.framework.exception.NotFoundException;
import com.xhj.springmvc.framework.handler.HandlerMethod;
import com.xhj.springmvc.framework.support.ServletWebRequest;
import org.springframework.core.MethodParameter;
import org.springframework.util.ObjectUtils;

import javax.servlet.http.HttpServletRequest;
import java.util.Map;

/**
 * RequestHeaderMethodArgumentResolver
 *
 * @author XJks
 * @description 获取请求头中的指定内容
 */

public class RequestHeaderMethodArgumentResolver implements HandlerMethodArgumentResolver {
    @Override
    public boolean supportsParameter(MethodParameter parameter) {
        return parameter.hasParameterAnnotation(RequestHeader.class) && parameter.getParameterType() != Map.class;
    }

    @Override
    public Object resolveArgument(MethodParameter parameter, HandlerMethod handlerMethod, ServletWebRequest servletWebRequest, CompositeConvert compositeConvert) throws Exception {
        String name = "";
        final RequestHeader parameterAnnotation = parameter.getParameterAnnotation(RequestHeader.class);
        name = parameterAnnotation.value().equals("") ? parameter.getParameterName() : parameterAnnotation.value();

        final HttpServletRequest request = servletWebRequest.getRequest();
        if (parameterAnnotation.require() && ObjectUtils.isEmpty(request.getHeader(name))) {
            throw new NotFoundException(handlerMethod.getPath() + "请求头没有携带: " + name);
        }
        return compositeConvert.convert(handlerMethod, parameter.getParameterType(), request.getHeader(name));

    }
}
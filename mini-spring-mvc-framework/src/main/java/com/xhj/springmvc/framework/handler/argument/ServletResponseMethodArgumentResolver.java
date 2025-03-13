package com.xhj.springmvc.framework.handler.argument;

import com.xhj.springmvc.framework.convert.CompositeConvert;
import com.xhj.springmvc.framework.handler.HandlerMethod;
import com.xhj.springmvc.framework.support.ServletWebRequest;
import org.springframework.core.MethodParameter;

import javax.servlet.http.HttpServletResponse;

/**
 * ServletResponseMethodArgumentResolver
 *
 * @author XJks
 * @description 直接将HttpServletResponse对象注入到方法参数中
 */

public class ServletResponseMethodArgumentResolver implements HandlerMethodArgumentResolver {
    @Override
    public boolean supportsParameter(MethodParameter parameter) {
        return parameter.getParameterType() == HttpServletResponse.class;
    }

    @Override
    public Object resolveArgument(MethodParameter parameter, HandlerMethod handlerMethod, ServletWebRequest servletWebRequest, CompositeConvert compositeConvert) throws Exception {
        return servletWebRequest.getResponse();
    }
}

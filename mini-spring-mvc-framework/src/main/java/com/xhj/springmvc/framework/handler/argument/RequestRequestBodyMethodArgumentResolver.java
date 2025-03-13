package com.xhj.springmvc.framework.handler.argument;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.xhj.springmvc.framework.annotation.RequestBody;
import com.xhj.springmvc.framework.convert.CompositeConvert;
import com.xhj.springmvc.framework.handler.HandlerMethod;
import com.xhj.springmvc.framework.support.ServletWebRequest;
import org.springframework.core.MethodParameter;

import javax.servlet.http.HttpServletRequest;
import java.io.BufferedReader;

/**
 * RequestRequestBodyMethodArgumentResolver
 *
 * @author XJks
 * @description 处理json
 */

public class RequestRequestBodyMethodArgumentResolver implements HandlerMethodArgumentResolver {
    ObjectMapper objectMapper = new ObjectMapper();

    @Override
    public boolean supportsParameter(MethodParameter parameter) {
        return parameter.hasParameterAnnotation(RequestBody.class);
    }

    @Override
    public Object resolveArgument(MethodParameter parameter, HandlerMethod handlerMethod, ServletWebRequest servletWebRequest, CompositeConvert compositeConvert) throws Exception {
        final String json = getJsonString(servletWebRequest.getRequest());
        return objectMapper.readValue(json, parameter.getParameterType());
    }

    public String getJsonString(HttpServletRequest request) {
        final StringBuilder builder = new StringBuilder();
        String line = null;
        try (final BufferedReader reader = request.getReader()) {
            while ((line = reader.readLine()) != null) {
                builder.append(line);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return builder.toString();
    }
}

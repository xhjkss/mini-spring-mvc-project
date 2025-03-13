package com.xhj.springmvc.framework.handler.returnvalue;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.PropertyAccessor;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.xhj.springmvc.framework.annotation.ResponseBody;
import com.xhj.springmvc.framework.support.ServletWebRequest;
import org.springframework.core.annotation.AnnotatedElementUtils;

import javax.servlet.http.HttpServletResponse;
import java.lang.reflect.Method;

/**
 * RequestResponseBodyMethodReturnValueHandler
 *
 * @author XJks
 * @description 处理方法上含有@ResponseBody注解的返回值
 */
public class RequestResponseBodyMethodReturnValueHandler implements HandlerMethodReturnValueHandler {
    // TODO:避免对应实体类没有get方法
    final ObjectMapper objectMapper = new ObjectMapper().setVisibility(PropertyAccessor.FIELD, JsonAutoDetect.Visibility.ANY);

    @Override
    public boolean supportsReturnType(Method method) {
        return AnnotatedElementUtils.hasAnnotation(method.getDeclaringClass(), ResponseBody.class) || AnnotatedElementUtils.hasAnnotation(method, ResponseBody.class);
    }

    @Override
    public void handleReturnValue(Object returnValue, ServletWebRequest servletWebRequest) throws Exception {
        final HttpServletResponse response = servletWebRequest.getResponse();
        response.setCharacterEncoding("UTF-8");
        response.setContentType("application/json");
        response.getWriter().println(objectMapper.writeValueAsString(returnValue));
        response.getWriter().flush();
    }
}


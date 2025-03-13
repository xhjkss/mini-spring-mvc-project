package com.xhj.springmvc.framework.handler.returnvalue;

import com.xhj.springmvc.framework.annotation.ResponseBody;
import com.xhj.springmvc.framework.support.ServletWebRequest;
import org.springframework.beans.BeanUtils;
import org.springframework.core.annotation.AnnotatedElementUtils;

import javax.servlet.http.HttpServletResponse;
import java.lang.reflect.Method;

/**
 * PrimitiveResponseMethodReturnValueHandler
 *
 * @author XJks
 * @description 处理方法返回值类型为基本数据类型及其包装类型的返回值
 */

public class PrimitiveResponseMethodReturnValueHandler implements HandlerMethodReturnValueHandler {
    @Override
    public boolean supportsReturnType(Method method) {
        return BeanUtils.isSimpleProperty(method.getReturnType()) && !(AnnotatedElementUtils.hasAnnotation(method.getDeclaringClass(), ResponseBody.class) || AnnotatedElementUtils.hasAnnotation(method, ResponseBody.class));
    }

    @Override
    public void handleReturnValue(Object returnValue, ServletWebRequest servletWebRequest) throws Exception {
        final HttpServletResponse response = servletWebRequest.getResponse();
        response.setCharacterEncoding("UTF-8");
        response.setContentType("application/json");
        response.getWriter().println(returnValue);
        response.getWriter().flush();
    }
}
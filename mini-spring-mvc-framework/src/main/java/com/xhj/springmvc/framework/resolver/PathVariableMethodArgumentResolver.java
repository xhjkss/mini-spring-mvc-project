package com.xhj.springmvc.framework.resolver;

import com.xhj.springmvc.framework.annotation.PathVariable;
import com.xhj.springmvc.framework.convert.CompositeConvert;
import com.xhj.springmvc.framework.handler.HandlerMethod;
import com.xhj.springmvc.framework.support.ServletWebRequest;
import org.springframework.core.MethodParameter;

import javax.servlet.http.HttpServletRequest;
import java.util.HashMap;
import java.util.Map;

/**
 * PathVariableMethodArgumentResolver
 *
 * @author XJks
 * @description 解析单个@PathVariable注解，获取路径参数，并组装成对应对象返回
 */

public class PathVariableMethodArgumentResolver implements HandlerMethodArgumentResolver {
    @Override
    public boolean supportsParameter(MethodParameter parameter) {
        return parameter.hasParameterAnnotation(PathVariable.class) && parameter.getParameterType() != Map.class;
    }

    @Override
    public Object resolveArgument(MethodParameter parameter, HandlerMethod handlerMethod, ServletWebRequest servletWebRequest, CompositeConvert compositeConvert) throws Exception {
        String name = "";
        Object result = null;

        // 1.获取 PathVariable 中的变量
        final PathVariable parameterAnnotation = parameter.getParameterAnnotation(PathVariable.class);
        name = parameterAnnotation.value().equals("") ? parameter.getParameterName() : parameterAnnotation.value();

        // 1.以 / 分割源path(HandlerMethod中保存的path)，找到变量，保存下标以及对应的变量
        final String path = handlerMethod.getPath();
        int index = -1;
        String[] split = path.split("/");
        for (int i = 0; i < split.length; i++) {
            final String s = split[i];
            if (s.contains("{") && s.contains("}") && s.contains(name)) {
                index = i;
                break;
            }
        }

        final HttpServletRequest request = servletWebRequest.getRequest();
        // 2.以 / 分割实际请求的requestURI，根据上一步找到的下标， 找到对应的值
        split = request.getRequestURI().split("/");
        if (index != -1) {
            result = split[index];
        }
        return compositeConvert.convert(handlerMethod, parameter.getParameterType(), result);
    }

}
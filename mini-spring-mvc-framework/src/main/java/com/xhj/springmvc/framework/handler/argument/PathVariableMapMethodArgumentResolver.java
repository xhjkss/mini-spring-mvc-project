package com.xhj.springmvc.framework.handler.argument;

import com.xhj.springmvc.framework.annotation.PathVariable;
import com.xhj.springmvc.framework.convert.CompositeConvert;
import com.xhj.springmvc.framework.handler.HandlerMethod;
import com.xhj.springmvc.framework.support.ServletWebRequest;
import org.springframework.core.MethodParameter;

import javax.servlet.http.HttpServletRequest;
import java.util.HashMap;
import java.util.Map;

/**
 * PathVariableMapMethodArgumentResolver
 *
 * @author XJks
 * @description 解析多个@PathVariable注解，获取路径参数，并组装成map返回
 */

public class PathVariableMapMethodArgumentResolver implements HandlerMethodArgumentResolver {


    @Override
    public boolean supportsParameter(MethodParameter parameter) {
        return parameter.hasParameterAnnotation(PathVariable.class) && parameter.getParameterType() == Map.class;
    }

    @Override
    public Object resolveArgument(MethodParameter parameter, HandlerMethod handlerMethod, ServletWebRequest servletWebRequest, CompositeConvert compositeConvert) throws Exception {
        // 目标: 将所有路径上的参数进行解析组装成map返回
        Map<Integer, String> indexMap = new HashMap<>();
        Map<String, Object> resultMap = new HashMap<>();

        // 1.以 / 分割源path(HandlerMethod中保存的path)，找到变量，保存下标以及对应的变量，保存相关信息至indexMap
        final String path = handlerMethod.getPath();
        String[] split = path.split("/");
        for (int i = 0; i < split.length; i++) {
            final String s = split[i];
            if (s.contains("{") && s.contains("}")) {
                indexMap.put(i, s.substring(1, s.length() - 1));
            }
        }

        final HttpServletRequest request = servletWebRequest.getRequest();
        // 2.以 / 分割实际请求的requestURI，根据上一步找到的下标， 找到对应的值，保存相关信息至resultMap
        split = request.getRequestURI().split("/");
        for (Integer index : indexMap.keySet()) {
            resultMap.put(indexMap.get(index), split[index]);
        }
        return resultMap;
    }
}
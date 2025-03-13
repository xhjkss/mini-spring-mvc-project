package com.xhj.springmvc.framework.handler.argument;

import com.xhj.springmvc.framework.annotation.RequestBody;
import com.xhj.springmvc.framework.convert.CompositeConvert;
import com.xhj.springmvc.framework.handler.HandlerMethod;
import com.xhj.springmvc.framework.multipart.MultipartFile;
import com.xhj.springmvc.framework.support.ServletWebRequest;
import org.springframework.core.MethodParameter;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * RequestParamMapMethodArgumentResolver
 *
 * @author XJks
 * @description 获取所有普通数据
 */

public class RequestParamMapMethodArgumentResolver implements HandlerMethodArgumentResolver {
    // TODO:写与不写@RequestParam都支持解析
    @Override
    public boolean supportsParameter(MethodParameter parameter) {
        final Class<?> parameterType = parameter.getParameterType();
        if (parameterType == HttpServletResponse.class || parameterType == HttpServletRequest.class) {
            return false;
        }
        if (isMultipartFile(parameter)) {
            return false;
        }
        if (parameter.hasParameterAnnotation(RequestBody.class)) {
            return false;
        }
        return parameterType == Map.class;
    }

    @Override
    public Object resolveArgument(MethodParameter parameter, HandlerMethod handlerMethod, ServletWebRequest servletWebRequest, CompositeConvert compositeConvert) throws Exception {
        Map<String, Object> resultMap = new HashMap<>();
        final HttpServletRequest request = servletWebRequest.getRequest();
        final Map<String, String[]> parameterMap = request.getParameterMap();
        parameterMap.forEach((k, v) -> {
            resultMap.put(k, v[0]);
        });
        return resultMap;
    }

    public static boolean isMultipartFile(MethodParameter parameter) {
        final Class<?> parameterType = parameter.getParameterType();
        if (parameterType == MultipartFile.class) {
            return true;
        }

        if (parameterType == List.class || parameterType == Collection.class) {
            // 获取集合中的泛型是否是MultipartFile []
            final Type genericParameterType = parameter.getGenericParameterType();
            ParameterizedType type = (ParameterizedType) genericParameterType;

            if (type.getActualTypeArguments()[0] == MultipartFile.class) {
                return true;
            }
        }

        if (parameterType.isArray() && parameterType.getComponentType() == MultipartFile.class) {
            return true;
        }
        return false;
    }
}
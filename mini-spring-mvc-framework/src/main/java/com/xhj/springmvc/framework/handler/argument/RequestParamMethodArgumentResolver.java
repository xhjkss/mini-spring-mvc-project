package com.xhj.springmvc.framework.handler.argument;

import com.xhj.springmvc.framework.annotation.RequestBody;
import com.xhj.springmvc.framework.annotation.RequestParam;
import com.xhj.springmvc.framework.convert.CompositeConvert;
import com.xhj.springmvc.framework.handler.HandlerMethod;
import com.xhj.springmvc.framework.multipart.MultipartFile;
import com.xhj.springmvc.framework.support.ServletWebRequest;
import org.springframework.beans.BeanUtils;
import org.springframework.core.MethodParameter;
import org.springframework.util.ReflectionUtils;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.lang.reflect.Field;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.List;
import java.util.Map;

/**
 * RequestParamMethodArgumentResolver
 *
 * @author XJks
 * @description 获取普通数据
 */

public class RequestParamMethodArgumentResolver implements HandlerMethodArgumentResolver {
    @Override
    public boolean supportsParameter(MethodParameter parameter) {
        final Class<?> parameterType = parameter.getParameterType();
        if (parameterType == HttpServletResponse.class || parameterType == HttpServletRequest.class) {
            return false;
        }
        if (isMultipartFile(parameter)) {
            return false;
        }
        if (parameterType == Map.class) {
            return false;
        }
        if (parameter.hasParameterAnnotation(RequestBody.class)) {
            return false;
        }
        return true;
    }


    // 需要处理对象 需要处理基本数据类型
    @Override
    public Object resolveArgument(MethodParameter parameter, HandlerMethod handlerMethod, ServletWebRequest servletWebRequest, CompositeConvert compositeConvert) throws Exception {
        final Class<?> parameterType = parameter.getParameterType();
        final HttpServletRequest request = servletWebRequest.getRequest();
        // 处理基本数据类型及其包装类
        if (BeanUtils.isSimpleProperty(parameterType)) {
            String name = parameter.getParameterName();
            if (parameter.hasParameterAnnotation(RequestParam.class)) {
                final RequestParam parameterAnnotation = parameter.getParameterAnnotation(RequestParam.class);
                name = parameterAnnotation.value().equals("") ? parameter.getParameterName() : parameterAnnotation.value();
            }
            return compositeConvert.convert(handlerMethod, parameterType, request.getParameter(name));
        } else {// 处理其他类型
            // TODO:如果当前标注了@RequestParam则报错，因为@RequestParam只能标注在基本数据类型上
            if (parameter.hasParameterAnnotation(RequestParam.class)) {
                throw new IllegalArgumentException(handlerMethod.getBean().getClass().getName() + " " + handlerMethod.getMethod().getName() + "@RequestParam 不支持标注在对象上");
            }else{
                // 1.获取所有参数
                final Map<String, String[]> parameterMap = request.getParameterMap();
                // 2.创建对象
                final Object o = ReflectionUtils.accessibleConstructor(parameterType).newInstance();
                // 3.遍历对象中的字段赋值
                final Field[] fields = parameterType.getDeclaredFields();
                initObject(parameterMap, o, fields, handlerMethod, compositeConvert);
                return o;
            }
        }
    }

    public void initObject(Map<String, String[]> parameterMap, Object obj, Field[] fields, HandlerMethod handlerMethod, CompositeConvert compositeConvert) throws Exception {
        for (Field field : fields) {
            final Class<?> type = field.getType();
            // 处理基本数据类型及其包装类
            if (BeanUtils.isSimpleProperty(type)) {
                if (parameterMap.containsKey(field.getName())) {
                    field.setAccessible(true);
                    field.set(obj, compositeConvert.convert(handlerMethod, type, parameterMap.get(field.getName())[0]));
                    field.setAccessible(false);
                }
            } else {// 处理其他类型
                final Object objTemp = ReflectionUtils.accessibleConstructor(type).newInstance();
                // 属性填充
                final Field[] fieldsTemp = type.getDeclaredFields();
                // TODO:递归填充对象
                initObject(parameterMap, objTemp, fieldsTemp, handlerMethod, compositeConvert);
                field.setAccessible(true);
                field.set(obj, objTemp);
                field.setAccessible(false);
            }
        }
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

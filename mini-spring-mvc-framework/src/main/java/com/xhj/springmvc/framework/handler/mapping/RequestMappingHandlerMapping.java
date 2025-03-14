package com.xhj.springmvc.framework.handler.mapping;

import com.xhj.springmvc.framework.annotation.ConvertType;
import com.xhj.springmvc.framework.annotation.ExceptionHandler;
import com.xhj.springmvc.framework.annotation.RequestMapping;
import com.xhj.springmvc.framework.convert.ConvertHandler;
import com.xhj.springmvc.framework.handler.ExceptionHandlerMethod;
import com.xhj.springmvc.framework.handler.HandlerMethod;
import org.springframework.context.ApplicationContext;
import org.springframework.core.annotation.AnnotatedElementUtils;
import org.springframework.stereotype.Controller;
import org.springframework.util.ObjectUtils;

import javax.servlet.http.HttpServletRequest;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * RequestMappingHandlerMapping
 *
 * @author XJks
 * @description 使用@RequestMapping注解的HandlerMapping映射器
 */
public class RequestMappingHandlerMapping extends AbstractHandlerMethodMapping {

    @Override
    protected void detectHandlerMethod(String name) throws Exception {
        // 获取当前类
        final ApplicationContext context = obtainApplicationContext();
        final Class<?> type = context.getType(name);

        // 获取当前类下的所有方法
        final Method[] methods = type.getDeclaredMethods();
        List<HandlerMethod> handlerMethods = new ArrayList<>();

        // 获得类上的路径
        String path = "";
        if (AnnotatedElementUtils.hasAnnotation(type, RequestMapping.class)) {
            final RequestMapping requestMapping = AnnotatedElementUtils.findMergedAnnotation(type, RequestMapping.class);
            final String value = requestMapping.value();
            path = value.equals("") ? "" : value;
        }

        // 收集对应HandlerMethod局部异常解析器
        Map<Class, ExceptionHandlerMethod> exceptionHandlerMethodMap = new HashMap<>();

        // 收集对应HandlerMethod局部类型转换器
        Map<Class, ConvertHandler> convertHandlerMap = new HashMap<>();

        final Object bean = context.getBean(name);
        for (Method method : methods) {
            // TODO:获取方法上存在@ExceptionHandler注解的方法
            if (AnnotatedElementUtils.hasAnnotation(method, ExceptionHandler.class)) {
                final ExceptionHandler exceptionHandler = AnnotatedElementUtils.findMergedAnnotation(method, ExceptionHandler.class);
                exceptionHandlerMethodMap.put(exceptionHandler.value(), new ExceptionHandlerMethod(bean, method));
            }

            // TODO:获取方法上存在@ConvertType注解的方法
            if (AnnotatedElementUtils.hasAnnotation(method, ConvertType.class)) {
                final ConvertType convertType = AnnotatedElementUtils.findMergedAnnotation(method, ConvertType.class);
                convertHandlerMap.put(convertType.value(), new ConvertHandler(bean, method));
            }

            // 获取方法上是否存在RequestMapping注解的方法
            if (AnnotatedElementUtils.hasAnnotation(method, RequestMapping.class)) {
                // 收集
                final HandlerMethod handlerMethod = new HandlerMethod(bean, method);
                // 获得方法上的路径
                final RequestMapping requestMapping = AnnotatedElementUtils.findMergedAnnotation(method, RequestMapping.class);
                final String value = requestMapping.value();
                String childPath = value.equals("") ? "" : value;
                handlerMethod.setRequestMethods(requestMapping.requestMethod());
                // 拼接
                handlerMethod.setPath(path + childPath);

                handlerMethods.add(handlerMethod);
            }
        }

        // 注册HandlerMethod
        if (!ObjectUtils.isEmpty(handlerMethods)) {
            for (HandlerMethod handlerMethod : handlerMethods) {
                handlerMethod.setExceptionHandlerMethodMap(exceptionHandlerMethodMap);
                handlerMethod.setConvertHandlerMap(convertHandlerMap);
                registerMapping(handlerMethod);
            }
        }
    }

    /**
     * 一个类标注了Controller就是handler，从当前类中找到所有标注了RequestMapping的方法 注册
     *
     * @param type
     * @return
     */
    @Override
    protected boolean isHandler(Class type) {
        return AnnotatedElementUtils.hasAnnotation(type, Controller.class);
    }

    @Override
    protected HandlerMethod getHandlerInternal(HttpServletRequest request) throws Exception {
        return lookupHandlerMethod(request);
    }
}
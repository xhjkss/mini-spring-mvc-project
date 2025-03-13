package com.xhj.springmvc.framework.handler.mapping;

import com.xhj.springmvc.framework.annotation.RequestMapping;
import com.xhj.springmvc.framework.handler.HandlerMethod;
import org.springframework.context.ApplicationContext;
import org.springframework.core.annotation.AnnotatedElementUtils;
import org.springframework.stereotype.Controller;
import org.springframework.util.ObjectUtils;

import javax.servlet.http.HttpServletRequest;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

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

        final Object bean = context.getBean(name);
        for (Method method : methods) {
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
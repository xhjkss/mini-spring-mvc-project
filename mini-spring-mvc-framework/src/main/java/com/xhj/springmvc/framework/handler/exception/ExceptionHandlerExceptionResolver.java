package com.xhj.springmvc.framework.handler.exception;

import com.xhj.springmvc.framework.annotation.ControllerAdvice;
import com.xhj.springmvc.framework.annotation.ExceptionHandler;
import com.xhj.springmvc.framework.handler.ExceptionHandlerMethod;
import com.xhj.springmvc.framework.handler.HandlerMethod;
import com.xhj.springmvc.framework.handler.ServletInvocableHandlerMethod;
import com.xhj.springmvc.framework.handler.argument.*;
import com.xhj.springmvc.framework.handler.returnvalue.CompositeHandlerMethodReturnValueHandler;
import com.xhj.springmvc.framework.handler.returnvalue.HandlerMethodReturnValueHandler;
import com.xhj.springmvc.framework.handler.returnvalue.PrimitiveResponseMethodReturnValueHandler;
import com.xhj.springmvc.framework.handler.returnvalue.RequestResponseBodyMethodReturnValueHandler;
import com.xhj.springmvc.framework.support.ServletWebRequest;
import org.springframework.beans.factory.BeanFactoryUtils;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ApplicationObjectSupport;
import org.springframework.core.annotation.AnnotatedElementUtils;
import org.springframework.util.ObjectUtils;


import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.lang.reflect.Method;
import java.util.*;

/**
 * ExceptionHandlerExceptionResolver
 *
 * @author XJks
 * @description 处理用户定义的异常解析器
 */
public class ExceptionHandlerExceptionResolver extends ApplicationObjectSupport implements HandlerExceptionResolver, InitializingBean {

    private int order;

    private CompositeHandlerMethodArgumentResolver compositeHandlerMethodArgumentResolver = new CompositeHandlerMethodArgumentResolver();

    private CompositeHandlerMethodReturnValueHandler compositeHandlerMethodReturnValueHandler = new CompositeHandlerMethodReturnValueHandler();

    private Map<Class, ExceptionHandlerMethod> exceptionHandlerMethodMap;

    @Override
    public Boolean resolveException(HttpServletRequest request, HttpServletResponse response, HandlerMethod handlerMethod, Exception ex) throws Exception {
        final ExceptionHandlerMethod exceptionHandlerMethod = getExceptionHandlerMethod(handlerMethod, ex);

        if (!ObjectUtils.isEmpty(exceptionHandlerMethod)) {
            final ServletWebRequest servletWebRequest = new ServletWebRequest(request, response);
            final ServletInvocableHandlerMethod servletInvocableHandlerMethod = new ServletInvocableHandlerMethod();
            // 保存异常信息
            Object[] providerArgs = {ex, exceptionHandlerMethod};

            servletInvocableHandlerMethod.setHandlerMethod(exceptionHandlerMethod);
            servletInvocableHandlerMethod.setCompositeHandlerMethodArgumentResolver(compositeHandlerMethodArgumentResolver);
            servletInvocableHandlerMethod.setCompositeHandlerMethodReturnValueHandler(compositeHandlerMethodReturnValueHandler);
            servletInvocableHandlerMethod.setExceptionHandlerMethodMap(exceptionHandlerMethodMap);
            servletInvocableHandlerMethod.invokeAndHandle(servletWebRequest, exceptionHandlerMethod, providerArgs);
            return true;
        }
        return false;
    }

    public ExceptionHandlerMethod getExceptionHandlerMethod(HandlerMethod handlerMethod, Exception ex) {
        Class aClass = ex.getClass();
        ExceptionHandlerMethod exceptionHandlerMethod = null;
        // 从局部寻求帮助，找handlerMethod内部存储的ExceptionHandlerMethod
        if (handlerMethod != null && handlerMethod.getExceptionHandlerMethodMap().size() != 0) {
            final Map<Class, ExceptionHandlerMethod> exMap = handlerMethod.getExceptionHandlerMethodMap();
            while (exceptionHandlerMethod == null) {
                exceptionHandlerMethod = exMap.get(aClass);
                aClass = aClass.getSuperclass();
                if (aClass == Throwable.class && exceptionHandlerMethod == null) {
                    break;
                }
            }
        }

        // 从全局寻求帮助
        aClass = ex.getClass();
        while (exceptionHandlerMethod == null) {
            exceptionHandlerMethod = this.exceptionHandlerMethodMap.get(aClass);
            aClass = aClass.getSuperclass();
            if (aClass == Throwable.class && exceptionHandlerMethod == null) {
                break;
            }
        }
        return exceptionHandlerMethod;
    }


    public void setOrder(int order) {
        this.order = order;
    }

    @Override
    public int getOrder() {
        return this.order;
    }

    @Override
    public void afterPropertiesSet() throws Exception {
        compositeHandlerMethodArgumentResolver.addResolvers(getDefaultArgumentResolver());
        compositeHandlerMethodReturnValueHandler.addMethodReturnValueHandlers(getDefaultMethodReturnValueHandler());
        initExceptionHandlerMethodMap();
    }

    // 获取默认的参数解析器
    public List<HandlerMethodArgumentResolver> getDefaultArgumentResolver() {
        final List<HandlerMethodArgumentResolver> resolvers = new ArrayList<>();
        resolvers.add(new PathVariableMethodArgumentResolver());
        resolvers.add(new PathVariableMapMethodArgumentResolver());
        resolvers.add(new RequestCookieMethodArgumentResolver());
        resolvers.add(new RequestHeaderMethodArgumentResolver());
        resolvers.add(new RequestHeaderMapMethodArgumentResolver());
        resolvers.add(new RequestPartMethodArgumentResolver());
        resolvers.add(new RequestParamMapMethodArgumentResolver());
        resolvers.add(new RequestParamMethodArgumentResolver());
        resolvers.add(new RequestRequestBodyMethodArgumentResolver());
        resolvers.add(new ServletResponseMethodArgumentResolver());
        resolvers.add(new ServletRequestMethodArgumentResolver());
        return resolvers;
    }

    // 获取默认的返回值处理器
    public List<HandlerMethodReturnValueHandler> getDefaultMethodReturnValueHandler() {
        final ArrayList<HandlerMethodReturnValueHandler> handlerMethodReturnValueHandlers = new ArrayList<>();
        handlerMethodReturnValueHandlers.add(new RequestResponseBodyMethodReturnValueHandler());
        handlerMethodReturnValueHandlers.add(new PrimitiveResponseMethodReturnValueHandler());
        return handlerMethodReturnValueHandlers;
    }

    // 初始化全局ExceptionHandlerMethod异常处理方法
    public void initExceptionHandlerMethodMap() {
        final ApplicationContext context = obtainApplicationContext();
        exceptionHandlerMethodMap = new HashMap<>();
        // 从容器当中拿带有@ControllerAdvice bean
        final String[] names = BeanFactoryUtils.beanNamesForAnnotationIncludingAncestors(context, ControllerAdvice.class);
        for (String name : names) {
            final Class<?> type = context.getType(name);
            final Method[] methods = type.getDeclaredMethods();
            for (Method method : methods) {
                if (AnnotatedElementUtils.hasAnnotation(method, ExceptionHandler.class)) {
                    final ExceptionHandler exceptionHandler = AnnotatedElementUtils.findMergedAnnotation(method, ExceptionHandler.class);
                    final Class<? extends Throwable> exType = exceptionHandler.value();
                    exceptionHandlerMethodMap.put(exType, new ExceptionHandlerMethod(context.getBean(name), method));
                }
            }
        }
    }
}

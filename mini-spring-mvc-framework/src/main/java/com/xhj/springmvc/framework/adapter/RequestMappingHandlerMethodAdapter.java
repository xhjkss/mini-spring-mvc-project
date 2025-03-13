package com.xhj.springmvc.framework.adapter;


import com.xhj.springmvc.framework.annotation.RequestMapping;
import com.xhj.springmvc.framework.convert.CompositeConvert;
import com.xhj.springmvc.framework.handler.HandlerMethod;
import com.xhj.springmvc.framework.handler.ServletInvocableHandlerMethod;
import com.xhj.springmvc.framework.resolver.*;
import com.xhj.springmvc.framework.support.ServletWebRequest;
import org.springframework.beans.factory.BeanFactoryUtils;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ApplicationObjectSupport;
import org.springframework.core.annotation.AnnotatedElementUtils;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.lang.reflect.Method;
import java.util.*;


/**
 * RequestMappingHandlerMethodAdapter
 *
 * @author XJks
 * @description 处理@RequestMapping注解相关HandlerMethod的适配器
 */
public class RequestMappingHandlerMethodAdapter extends ApplicationObjectSupport implements HandlerMethodAdapter, InitializingBean {

    private int order;

    private CompositeHandlerMethodArgumentResolver compositeHandlerMethodArgumentResolver = new CompositeHandlerMethodArgumentResolver();

    private CompositeConvert compositeConvert = new CompositeConvert();

    public void setOrder(int order) {
        this.order = order;
    }

    @Override
    public int getOrder() {
        return this.order;
    }

    @Override
    public boolean support(HandlerMethod handlerMethod) {
        return AnnotatedElementUtils.hasAnnotation(handlerMethod.getMethod(), RequestMapping.class);
    }

    @Override
    public void handle(HttpServletRequest req, HttpServletResponse res, HandlerMethod handlerMethod) throws Exception {
        final ServletWebRequest servletWebRequest = new ServletWebRequest(req, res);
        final ServletInvocableHandlerMethod invocableMethod = new ServletInvocableHandlerMethod();
        invocableMethod.setHandlerMethod(handlerMethod);
        invocableMethod.setCompositeConvert(compositeConvert);
        invocableMethod.setCompositeHandlerMethodArgumentResolver(compositeHandlerMethodArgumentResolver);
        invocableMethod.invokeAndHandle(servletWebRequest, handlerMethod);
    }

    @Override
    public void afterPropertiesSet() throws Exception {
        compositeHandlerMethodArgumentResolver.addResolvers(getDefaultArgumentResolver());
    }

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
}

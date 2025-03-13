package com.xhj.springmvc.framework.adapter;


import com.xhj.springmvc.framework.annotation.RequestMapping;
import com.xhj.springmvc.framework.handler.HandlerMethod;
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
public class RequestMappingHandlerMethodAdapter implements HandlerMethodAdapter {

    private int order;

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
    public void handle(HttpServletRequest req, HttpServletResponse res, HandlerMethod handler) throws Exception {
        //TODO:具体的请求处理，之后实现
    }
}

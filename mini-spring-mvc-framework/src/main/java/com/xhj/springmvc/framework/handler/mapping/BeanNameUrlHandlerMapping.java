package com.xhj.springmvc.framework.handler.mapping;

import com.xhj.springmvc.framework.handler.HandlerMethod;

import javax.servlet.http.HttpServletRequest;

/**
 * BeanNameUrlHandlerMapping
 *
 * @author XJks
 * @description 根据beanName来映射请求，目前未实现
 */

public class BeanNameUrlHandlerMapping extends AbstractHandlerMethodMapping {

    @Override
    protected boolean isHandler(Class type) {
        return false;
    }

    @Override
    protected void detectHandlerMethod(String name) throws Exception {

    }

    @Override
    protected HandlerMethod getHandlerInternal(HttpServletRequest request) throws Exception {
        return null;
    }
}


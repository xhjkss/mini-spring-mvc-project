package com.xhj.springmvc.framework.context;

import org.springframework.beans.factory.Aware;

import javax.servlet.ServletContext;

/**
 * ServletContextAware
 *
 * @author XJks
 * @description 实现该接口的类，可以获取到ServletContext
 */

public interface ServletContextAware extends Aware {

    /**
     * 为实现该接口的类设置ServletContext
     *
     * @param servletContext
     */
    void setServletContext(ServletContext servletContext);
}
package com.xhj.springmvc.framework;

import javax.servlet.ServletContext;

/**
 * WebApplicationInitializer
 *
 * @author XJks
 * @description TODO:模仿ServletContainerInitializer类，实现WebApplicationInitializer的类，可以利用SCI机制调用onStatUp()创建对应类，比如创建DispatcherServlet
 */

public interface WebApplicationInitializer {
    /**
     * TODO:模仿ServletContainerInitializer类，实现WebApplicationInitializer的类，可以利用SCI机制调用onStatUp()创建对应类，比如创建DispatcherServlet
     *
     * @param servletContext
     */
    void onStartUp(ServletContext servletContext);
}
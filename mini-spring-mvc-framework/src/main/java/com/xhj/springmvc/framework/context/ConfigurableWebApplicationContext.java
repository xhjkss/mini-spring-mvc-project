package com.xhj.springmvc.framework.context;

import javax.servlet.ServletConfig;
import javax.servlet.ServletContext;

/**
 * ConfigurableWebApplicationContext
 *
 * @author XJks
 * @description 可配置的Web应用上下文接口
 */

public interface ConfigurableWebApplicationContext extends WebApplicationContext {

    /**
     * 设置根上下文名称
     *
     * @param servletContext
     */
    void setServletContext(ServletContext servletContext);

    /**
     * 设置Servlet配置
     *
     * @param servletConfig
     */
    void setServletConfig(ServletConfig servletConfig);

    /**
     * 获取Servlet上下文
     *
     * @return
     */
    ServletContext getServletContext();

    /**
     * 获取Servlet配置
     *
     * @return
     */
    ServletConfig getServletConfig();
}


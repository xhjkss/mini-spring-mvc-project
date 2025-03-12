package com.xhj.springmvc.framework.context;

import org.springframework.beans.factory.Aware;

import javax.servlet.ServletConfig;

/**
 * ServletConfigAware
 *
 * @author XJks
 * @description 使用该接口的bean可以拿到ServletConfig
 */

public interface ServletConfigAware extends Aware {

    /**
     * 为bean设置ServletConfig
     *
     * @param servletConfig
     */
    void setServletConfig(ServletConfig servletConfig);
}


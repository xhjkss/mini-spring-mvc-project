package com.xhj.springmvc.framework.context;

import org.springframework.context.ApplicationContext;

/**
 * WebApplicationContext
 *
 * @author XJks
 * @description Web应用上下文接口
 */

public interface WebApplicationContext extends ApplicationContext {
    /**
     * 根上下文名称
     */
    String ROOT_WEB_APPLICATION_CONTEXT_NAME = WebApplicationContext.class.getName() + "ROOT";

    /**
     * 子上下文名称
     */
    String CHILD_WEB_APPLICATION_CONTEXT_NAME = WebApplicationContext.class.getName() + ".CHILD";
}

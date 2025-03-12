package com.xhj.springmvc.framework;

import com.xhj.springmvc.framework.context.AnnotationConfigWebApplicationContext;
import com.xhj.springmvc.framework.context.WebApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.util.ObjectUtils;

import javax.servlet.Filter;

/**
 * AbstractAnnotationConfigDispatcherServletInitializer
 *
 * @author XJks
 * @description 基于注解的DispatcherServlet初始化器
 */

public abstract class AbstractAnnotationConfigDispatcherServletInitializer extends AbstractDispatcherServletInitializer {

    @Override
    protected AnnotationConfigApplicationContext createRootApplicationContext() {

        final Class<?>[] rootConfigClasses = getRootConfigClasses();
        if (!ObjectUtils.isEmpty(rootConfigClasses)) {
            final AnnotationConfigApplicationContext rootContext = new AnnotationConfigApplicationContext();
            rootContext.register(rootConfigClasses);
            return rootContext;
        }
        return null;
    }

    @Override
    protected WebApplicationContext createWebApplicationContext() {

        final Class<?>[] webConfigClasses = getWebConfigClasses();
        if (!ObjectUtils.isEmpty(webConfigClasses)) {
            final AnnotationConfigWebApplicationContext webContext = new AnnotationConfigWebApplicationContext();
            webContext.register(webConfigClasses);
            return webContext;
        }
        return null;
    }

    @Override
    protected Filter[] getFilters() {
        return new Filter[0];
    }

}
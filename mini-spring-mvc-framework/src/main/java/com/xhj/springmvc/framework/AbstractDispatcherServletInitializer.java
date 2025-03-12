package com.xhj.springmvc.framework;

import com.xhj.springmvc.framework.context.WebApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.util.ObjectUtils;

import javax.servlet.Filter;
import javax.servlet.MultipartConfigElement;
import javax.servlet.ServletContext;
import javax.servlet.ServletRegistration;

/**
 * AbstractDispatcherServletInitializer
 *
 * @author XJks
 * @description 抽象类，用于初始化DispatcherServlet
 */

public abstract class AbstractDispatcherServletInitializer implements WebApplicationInitializer {


    public static final String DEFAULT_SERVLET_NAME = "dispatcher";

    public static final String DEFAULT_FILTER_NAME = "filters";

    public static final int M = 1024 * 1024;

    @Override
    public void onStartUp(ServletContext servletContext) {

        // 创建父容器
        final AnnotationConfigApplicationContext rootApplicationContext = createRootApplicationContext();

        // 父容器放入 servletContext
        servletContext.setAttribute(WebApplicationContext.ROOT_WEB_APPLICATION_CONTEXT_NAME, rootApplicationContext);

        // 刷新父容器 -> 在源码当中通过servlet 事件进行refresh
        rootApplicationContext.refresh();

        // 创建子容器
        final WebApplicationContext webApplicationContext = createWebApplicationContext();

        // 创建DispatcherServlet
        final DispatcherServlet dispatcherServlet = new DispatcherServlet(webApplicationContext);
        final ServletRegistration.Dynamic dynamic = servletContext.addServlet(DEFAULT_SERVLET_NAME, dispatcherServlet);

        // 配置
        dynamic.setLoadOnStartup(1);
        final MultipartConfigElement configElement = new MultipartConfigElement(null, 5 * M, 5 * M, 5);
        dynamic.setMultipartConfig(configElement);
        dynamic.addMapping(getMappings());
        final Filter[] filters = getFilters();
        if (!ObjectUtils.isEmpty(filters)) {
            for (Filter filter : filters) {
                servletContext.addFilter(DEFAULT_FILTER_NAME, filter);
            }
        }
    }

    // 过滤器
    protected abstract Filter[] getFilters();

    // 映射器
    protected String[] getMappings() {
        return new String[]{"/"};
    }

    // 创建父容器
    protected abstract AnnotationConfigApplicationContext createRootApplicationContext();

    // 创建子容器
    protected abstract WebApplicationContext createWebApplicationContext();

    // 获取包扫描配置类
    protected abstract Class<?>[] getRootConfigClasses();

    protected abstract Class<?>[] getWebConfigClasses();
}


package com.xhj.springmvc.framework.context;

import org.springframework.beans.BeansException;
import org.springframework.beans.factory.config.BeanPostProcessor;

import javax.servlet.ServletConfig;
import javax.servlet.ServletContext;

/**
 * ServletBeanPostProcess
 *
 * @author XJks
 * @description 处理实现了ServletContextAware和ServletConfigAware接口的bean
 */

public class ServletBeanPostProcessor implements BeanPostProcessor {

    private ServletContext servletContext;

    private ServletConfig servletConfig;

    public ServletBeanPostProcessor(ServletContext servletContext, ServletConfig servletConfig) {
        this.servletConfig = servletConfig;
        this.servletContext = servletContext;
    }


    /**
     * 用户想拿到ServletContext或ServletConfig 需要自行实现ServletContextAware或ServletConfigAware接口,通过该接口获取属性
     *
     * @param bean
     * @param beanName
     * @return
     * @throws BeansException
     */
    @Override
    public Object postProcessBeforeInitialization(Object bean, String beanName) throws BeansException {

        if (bean != null && bean instanceof ServletConfigAware) {
            ((ServletConfigAware) bean).setServletConfig(this.servletConfig);
        }

        if (bean != null && bean instanceof ServletContextAware) {
            ((ServletContextAware) bean).setServletContext(this.servletContext);
        }
        return bean;
    }
}

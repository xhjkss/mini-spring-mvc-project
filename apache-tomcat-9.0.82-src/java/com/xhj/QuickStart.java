package com.xhj;

import com.xhj.config.AppConfig;
import com.xhj.springmvc.framework.AbstractAnnotationConfigDispatcherServletInitializer;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.support.DefaultListableBeanFactory;
import org.springframework.context.support.AbstractRefreshableConfigApplicationContext;

import java.io.IOException;

/**
 * QuickStart
 *
 * @author XJks
 * @description 应用启动类
 */

public class QuickStart extends AbstractAnnotationConfigDispatcherServletInitializer{
    @Override
    protected Class<?>[] getRootConfigClasses() {
        return new Class[]{AppConfig.class};
    }

    @Override
    protected Class<?>[] getWebConfigClasses() {
        return new Class[]{AppConfig.class};
    }
}

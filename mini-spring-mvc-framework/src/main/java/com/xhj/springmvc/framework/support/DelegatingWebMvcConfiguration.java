package com.xhj.springmvc.framework.support;

import org.springframework.beans.factory.annotation.Autowired;


import java.util.List;

/**
 * DelegatingWebMvcConfiguration
 *
 * @author XJks
 * @description 初始化组件，并且留拓展点给子类
 */
public class DelegatingWebMvcConfiguration extends WebMvcConfigurationSupport {

    private CompositeWebMvcConfigurer compositeWebMvcConfigurer = new CompositeWebMvcConfigurer();

    @Autowired(required = false)
    public void setCompositeWebMvcConfigurer(List<WebMvcConfigurer> webMvcConfigurers) {
        compositeWebMvcConfigurer.addWebMvcConfigurers(webMvcConfigurers);
    }
}

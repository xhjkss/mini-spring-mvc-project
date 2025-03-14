package com.xhj.springmvc.framework.support;

import java.util.ArrayList;
import java.util.List;

/**
 * CompositeWebMvcConfigurer
 *
 * @author XJks
 * @description 保存所有的WebMvcConfigurer，通过操作WebMvcConfigurer的方法生成对应的bean
 */

public class CompositeWebMvcConfigurer implements WebMvcConfigurer {

    private List<WebMvcConfigurer> webMvcConfigurers = new ArrayList<>();

    public void addWebMvcConfigurers(List<WebMvcConfigurer> webMvcConfigurers) {
        this.webMvcConfigurers.addAll(webMvcConfigurers);
    }
}
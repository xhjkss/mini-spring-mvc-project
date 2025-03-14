package com.xhj.springmvc.starter.config;


import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

/**
 * MultipartFileProperties
 *
 * @author XJks
 * @description 文件配置信息
 */
@ConfigurationProperties(prefix = "mini-spring-mvc.multipart")
@EnableConfigurationProperties(MultipartFileProperties.class)
public class MultipartFileProperties {

    private Long fileSize;

    public Long getFileSize() {
        return fileSize;
    }

    public void setFileSize(Long fileSize) {
        this.fileSize = fileSize;
    }
}

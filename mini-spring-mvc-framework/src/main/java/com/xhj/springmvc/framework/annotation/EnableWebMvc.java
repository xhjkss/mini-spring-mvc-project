package com.xhj.springmvc.framework.annotation;

import com.xhj.springmvc.framework.support.DelegatingWebMvcConfiguration;
import org.springframework.context.annotation.Import;


import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * @EnableWebMvc
 *
 * @author XJks
 * @description 开启此注解，可以使用自定义的相关组件
 */
@Target({ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
@Import(DelegatingWebMvcConfiguration.class)//导入DelegatingWebMvcConfiguration类，生成对应bean
public @interface EnableWebMvc {

}

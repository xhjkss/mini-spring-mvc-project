package com.xhj.springmvc.framework.handler.argument;

import com.xhj.springmvc.framework.convert.CompositeConvert;
import com.xhj.springmvc.framework.handler.HandlerMethod;
import com.xhj.springmvc.framework.support.ServletWebRequest;
import org.springframework.core.MethodParameter;

/**
 * HandlerMethodArgumentResolver
 *
 * @author XJks
 * @description HandlerMethod参数解析器
 */

public interface HandlerMethodArgumentResolver {

    /**
     * 判断当前参数是否支持解析
     *
     * @param parameter
     * @return
     */
    boolean supportsParameter(MethodParameter parameter);

    /**
     * 解析参数
     *
     * @param parameter
     * @param handlerMethod
     * @param servletWebRequest
     * @param convertComposite
     * @return
     * @throws Exception
     */
    Object resolveArgument(MethodParameter parameter, HandlerMethod handlerMethod, ServletWebRequest servletWebRequest, CompositeConvert convertComposite) throws Exception;
}


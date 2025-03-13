package com.xhj.springmvc.framework.handler.exception;

import com.xhj.springmvc.framework.handler.HandlerMethod;
import org.springframework.core.Ordered;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


/**
 * HandlerExceptionResolver
 *
 * @author XJks
 * @description 异常处理器
 */
public interface HandlerExceptionResolver extends Ordered {
    /**
     * 处理异常
     *
     * @param request
     * @param response
     * @param handlerMethod
     * @param ex
     * @return
     * @throws Exception
     */
    Boolean resolveException(HttpServletRequest request, HttpServletResponse response, HandlerMethod handlerMethod, Exception ex) throws Exception;
}

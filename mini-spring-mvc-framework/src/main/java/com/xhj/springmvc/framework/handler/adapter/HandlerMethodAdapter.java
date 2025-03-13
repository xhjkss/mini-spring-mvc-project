package com.xhj.springmvc.framework.handler.adapter;

import com.xhj.springmvc.framework.handler.HandlerMethod;
import org.springframework.core.Ordered;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * HandlerMethodAdapter
 *
 * @author XJks
 * @description 调用HandlerMethod的适配器接口
 */

public interface HandlerMethodAdapter extends Ordered {

    /**
     * 判断是否支持该HandlerMethod
     *
     * @param handlerMethod
     * @return
     */
    boolean support(HandlerMethod handlerMethod);

    /**
     * 调用HandlerMethod处理请求
     *
     * @param req
     * @param res
     * @param handler
     * @throws Exception
     */
    void handle(HttpServletRequest req, HttpServletResponse res, HandlerMethod handler) throws Exception;
}


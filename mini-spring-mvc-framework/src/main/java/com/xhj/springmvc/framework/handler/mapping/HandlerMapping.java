package com.xhj.springmvc.framework.handler.mapping;

import com.xhj.springmvc.framework.handler.HandlerExecutionChain;
import org.springframework.core.Ordered;

import javax.servlet.http.HttpServletRequest;

/**
 * HandlerMapping
 *
 * @author XJks
 * @description 处理器映射器接口
 */

public interface HandlerMapping extends Ordered {

    /**
     * 根据请求获取处理器执行链
     *
     * @param request
     * @return
     * @throws Exception
     */
    HandlerExecutionChain getHandlerExecutionChain(HttpServletRequest request) throws Exception;
}


package com.xhj.springmvc.framework.handler;

/**
 * HandlerExecutionChain
 *
 * @author XJks
 * @description Handler执行链
 */

public class HandlerExecutionChain {

    private final HandlerMethod handlerMethod;

    public HandlerExecutionChain(HandlerMethod handlerMethod) {
        this.handlerMethod = handlerMethod;
    }

    public HandlerMethod getHandlerMethod() {
        return handlerMethod;
    }
}

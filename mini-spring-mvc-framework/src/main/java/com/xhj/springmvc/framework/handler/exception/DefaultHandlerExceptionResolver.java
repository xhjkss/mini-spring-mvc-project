package com.xhj.springmvc.framework.handler.exception;


import com.xhj.springmvc.framework.exception.ConvertException;
import com.xhj.springmvc.framework.exception.HttpRequestMethodNotSupportException;
import com.xhj.springmvc.framework.exception.NotFoundException;
import com.xhj.springmvc.framework.handler.HandlerMethod;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * DefaultHandlerExceptionResolver
 *
 * @author XJks
 * @description 默认异常处理器
 */
public class DefaultHandlerExceptionResolver implements HandlerExceptionResolver {

    private int order;

    @Override
    public Boolean resolveException(HttpServletRequest request, HttpServletResponse response, HandlerMethod handlerMethod, Exception ex) throws IOException {

        final Class<? extends Exception> type = ex.getClass();
        if (type == ConvertException.class) {
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, ex.getMessage());
            return true;
        } else if (type == HttpRequestMethodNotSupportException.class) {
            response.sendError(HttpServletResponse.SC_METHOD_NOT_ALLOWED, ex.getMessage());
            return true;
        } else if (type == NotFoundException.class) {
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, ex.getMessage());
            return true;
        }
        return false;
    }

    public void setOrder(int order) {
        this.order = order;
    }

    @Override
    public int getOrder() {
        return 1;
    }
}

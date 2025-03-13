package com.xhj.springmvc.framework.exception;

/**
 * HttpRequestMethodNotSupportException
 *
 * @author XJks
 * @description Http请求方法不支持异常
 */
public class HttpRequestMethodNotSupportException extends Exception {
    public HttpRequestMethodNotSupportException(String message) {
        super(message);
    }
}

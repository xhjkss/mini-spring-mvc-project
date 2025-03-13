package com.xhj.springmvc.framework.exception;

/**
 * HandlerExceptionResolver
 *
 * @author XJks
 * @description 类型转换异常
 */
public class ConvertException extends Exception {
    public ConvertException(String message) {
        super(message);
    }
}

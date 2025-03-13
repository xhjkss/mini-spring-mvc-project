package com.xhj.springmvc.framework.exception;

/**
 * NotFoundException
 *
 * @author XJks
 * @description 资源未找到或方法未找到异常
 */
public class NotFoundException extends Exception {
    public NotFoundException(String message) {
        super(message);
    }
}

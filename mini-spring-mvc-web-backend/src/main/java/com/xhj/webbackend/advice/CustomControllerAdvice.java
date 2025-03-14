package com.xhj.webbackend.advice;


import com.xhj.springmvc.framework.annotation.ConvertType;
import com.xhj.springmvc.framework.annotation.ExceptionHandler;
import com.xhj.springmvc.framework.annotation.RestControllerAdvice;
import com.xhj.webbackend.exception.CustomException;

/**
 * CustomControllerAdvice
 *
 * @author XJks
 * @description 自定义全局异常处理以及类型转换方法
 */

@RestControllerAdvice
public class CustomControllerAdvice {

    @ExceptionHandler(CustomException.class)
    public String handleException(CustomException e) {
        String exMsg = "全局异常处理，异常信息：" + e.getMessage();
        System.out.println(exMsg);
        return exMsg;
    }

    @ConvertType(Double.class)
    public Double convertType(String arg) {
        return Double.parseDouble(arg);
    }
}

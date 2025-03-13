package com.xhj.springmvc.framework.convert;

import com.xhj.springmvc.framework.handler.HandlerMethod;
import org.springframework.util.ObjectUtils;

import java.lang.reflect.Method;

/**
 * ConvertHandler
 *
 * @author XJks
 * @description 转换处理器
 */
public class ConvertHandler extends HandlerMethod {
    public ConvertHandler(Object bean, Method method) {
        super(bean, method);
    }

    public Object convert(Object arg) throws Exception {
        if (ObjectUtils.isEmpty(arg)) {
            return null;
        }
        return this.getMethod().invoke(this.getBean(), arg);
    }
}

package com.xhj.springmvc.framework.convert;

import com.xhj.springmvc.framework.handler.HandlerMethod;

/**
 * CompositeConvert
 *
 * @author XJks
 * @description 组合的转换器
 */

public class CompositeConvert {

    /**
     * 将parameterObject转换为parameterType类型的对象
     *
     * @param handlerMethod
     * @param parameterType
     * @param parameterObject
     * @return
     * @throws Exception
     */
    public Object convert(HandlerMethod handlerMethod, Class<?> parameterType, Object parameterObject) throws Exception {
        return new String("CompositeConvert");
    }
}

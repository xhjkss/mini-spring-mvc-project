package com.xhj.springmvc.framework.convert;

import com.xhj.springmvc.framework.exception.ConvertException;
import com.xhj.springmvc.framework.exception.NotFoundException;
import com.xhj.springmvc.framework.handler.HandlerMethod;
import org.springframework.util.ObjectUtils;

import java.util.HashMap;
import java.util.Map;

/**
 * CompositeConvert
 *
 * @author XJks
 * @description 组合的转换器
 */

public class CompositeConvert {

    private Map<Class, ConvertHandler> convertMap = new HashMap<>();

    public void addConvertMap(Map<Class, ConvertHandler> convertMap) {
        this.convertMap.putAll(convertMap);
    }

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
        // TODO:当前是全局的类型转换器
        if (convertMap.containsKey(parameterType)) {
            final ConvertHandler convertHandler = convertMap.get(parameterType);
            try {
                return convertHandler.convert(parameterObject);
            } catch (Exception e) {
                // 类型转换异常
                e.printStackTrace();
                throw new ConvertException("参数类型转换失败");
            }
        }
        throw new NotFoundException(parameterType.getName() + "没有该参数类型的类型转换器");
    }
}

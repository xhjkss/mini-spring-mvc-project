package com.xhj.springmvc.framework.convert;

/**
 * FloatConvert
 *
 * @author XJks
 * @description Float类型转换器
 */
public class FloatConvert extends Convert<Float> {
    public FloatConvert(Class<Float> type) {
        super(type);
    }

    @Override
    public Object convert(Object arg) throws Exception {
        return defaultConvert(arg.toString());
    }
}

package com.xhj.springmvc.framework.convert;

/**
 * IntegerConvert
 *
 * @author XJks
 * @description Integer类型转换器
 */
public class IntegerConvert extends Convert<Integer> {
    public IntegerConvert(Class<Integer> type) {
        super(type);
    }

    @Override
    public Object convert(Object arg) throws Exception {
        return defaultConvert(arg.toString());
    }
}

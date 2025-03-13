package com.xhj.springmvc.framework.convert;

/**
 * LongConvert
 *
 * @author XJks
 * @description Long类型转换器
 */
public class LongConvert extends Convert<Long> {
    public LongConvert(Class<Long> type) {
        super(type);
    }

    @Override
    public Object convert(Object arg) throws Exception {
        return defaultConvert(arg.toString());
    }
}

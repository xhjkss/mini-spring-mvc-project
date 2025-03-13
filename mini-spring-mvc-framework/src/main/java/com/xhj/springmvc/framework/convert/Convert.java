package com.xhj.springmvc.framework.convert;

/**
 * Convert
 *
 * @author XJks
 * @description 类型转换器
 */
public abstract class Convert<T> {

    protected Class<T> type;

    public Class<T> getType() {
        return type;
    }

    public Convert(Class<T> type) {
        this.type = type;
    }

    protected abstract Object convert(Object arg) throws Exception;

    protected Object defaultConvert(String text) throws Exception {
        return type.getConstructor(String.class).newInstance(text);
    }
}

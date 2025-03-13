package com.xhj.springmvc.framework.convert;

import java.util.Date;

/**
 * DateConvert
 *
 * @author XJks
 * @description Date类型转换器
 */
public class DateConvert extends Convert<Date>{
    public DateConvert(Class<Date> type) {
        super(type);
    }

    @Override
    public Object convert(Object arg) throws Exception {
        return defaultConvert(arg.toString());
    }
}

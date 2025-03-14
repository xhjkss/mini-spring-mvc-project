package com.xhj.springmvc.framework.handler.adapter;


import com.xhj.springmvc.framework.annotation.ControllerAdvice;
import com.xhj.springmvc.framework.annotation.ConvertType;
import com.xhj.springmvc.framework.annotation.RequestMapping;
import com.xhj.springmvc.framework.convert.*;
import com.xhj.springmvc.framework.handler.HandlerMethod;
import com.xhj.springmvc.framework.handler.ServletInvocableHandlerMethod;
import com.xhj.springmvc.framework.handler.argument.*;
import com.xhj.springmvc.framework.handler.returnvalue.CompositeHandlerMethodReturnValueHandler;
import com.xhj.springmvc.framework.handler.returnvalue.HandlerMethodReturnValueHandler;
import com.xhj.springmvc.framework.handler.returnvalue.RequestResponseBodyMethodReturnValueHandler;
import com.xhj.springmvc.framework.handler.returnvalue.PrimitiveResponseMethodReturnValueHandler;
import com.xhj.springmvc.framework.support.*;
import org.springframework.beans.factory.BeanFactoryUtils;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ApplicationObjectSupport;
import org.springframework.core.annotation.AnnotatedElementUtils;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.lang.reflect.Method;
import java.util.*;


/**
 * RequestMappingHandlerMethodAdapter
 *
 * @author XJks
 * @description 处理@RequestMapping注解相关HandlerMethod的适配器
 */
public class RequestMappingHandlerMethodAdapter extends ApplicationObjectSupport implements HandlerMethodAdapter, InitializingBean {

    private int order;

    private CompositeHandlerMethodArgumentResolver compositeHandlerMethodArgumentResolver = new CompositeHandlerMethodArgumentResolver();

    private CompositeConvert compositeConvert = new CompositeConvert();

    private CompositeHandlerMethodReturnValueHandler compositeHandlerMethodReturnValueHandler = new CompositeHandlerMethodReturnValueHandler();

    public void setOrder(int order) {
        this.order = order;
    }

    @Override
    public int getOrder() {
        return this.order;
    }

    @Override
    public boolean support(HandlerMethod handlerMethod) {
        return AnnotatedElementUtils.hasAnnotation(handlerMethod.getMethod(), RequestMapping.class);
    }

    @Override
    public void handle(HttpServletRequest req, HttpServletResponse res, HandlerMethod handlerMethod) throws Exception {
        final ServletWebRequest servletWebRequest = new ServletWebRequest(req, res);
        final ServletInvocableHandlerMethod invocableMethod = new ServletInvocableHandlerMethod();
        invocableMethod.setHandlerMethod(handlerMethod);
        invocableMethod.setCompositeConvert(compositeConvert);
        invocableMethod.setCompositeHandlerMethodArgumentResolver(compositeHandlerMethodArgumentResolver);
        invocableMethod.setCompositeHandlerMethodReturnValueHandler(compositeHandlerMethodReturnValueHandler);
        invocableMethod.invokeAndHandle(servletWebRequest, handlerMethod);
    }

    @Override
    public void afterPropertiesSet() throws Exception {
        compositeHandlerMethodArgumentResolver.addResolvers(getDefaultArgumentResolver());
        compositeConvert.addConvertMap(getDefaultConvert());
        // 获取用户的全局类型转换器
        compositeConvert.addConvertMap(getCustomConvertMap());
        compositeHandlerMethodReturnValueHandler.addMethodReturnValueHandlers(getDefaultMethodReturnValueHandler());
    }

    // 获取默认的参数解析器
    public List<HandlerMethodArgumentResolver> getDefaultArgumentResolver() {
        final List<HandlerMethodArgumentResolver> resolvers = new ArrayList<>();
        resolvers.add(new PathVariableMethodArgumentResolver());
        resolvers.add(new PathVariableMapMethodArgumentResolver());
        resolvers.add(new RequestCookieMethodArgumentResolver());
        resolvers.add(new RequestHeaderMethodArgumentResolver());
        resolvers.add(new RequestHeaderMapMethodArgumentResolver());
        resolvers.add(new RequestPartMethodArgumentResolver());
        resolvers.add(new RequestParamMapMethodArgumentResolver());
        resolvers.add(new RequestParamMethodArgumentResolver());
        resolvers.add(new RequestRequestBodyMethodArgumentResolver());
        resolvers.add(new ServletResponseMethodArgumentResolver());
        resolvers.add(new ServletRequestMethodArgumentResolver());
        return resolvers;
    }

    // 获取默认的类型转换器
    public Map<Class, ConvertHandler> getDefaultConvert() {
        final Map<Class, ConvertHandler> convertMap = new HashMap<>();
        convertMap.put(Integer.class, getConvertHandler(new IntegerConvert(Integer.class)));
        convertMap.put(int.class, getConvertHandler(new IntegerConvert(Integer.class)));
        convertMap.put(String.class, getConvertHandler(new StringConvert(String.class)));
        convertMap.put(Long.class, getConvertHandler(new LongConvert(Long.class)));
        convertMap.put(long.class, getConvertHandler(new LongConvert(Long.class)));
        convertMap.put(Float.class, getConvertHandler(new FloatConvert(Float.class)));
        convertMap.put(float.class, getConvertHandler(new FloatConvert(Float.class)));
        convertMap.put(Boolean.class, getConvertHandler(new BooleanConvert(Boolean.class)));
        convertMap.put(boolean.class, getConvertHandler(new BooleanConvert(Boolean.class)));
        convertMap.put(Byte.class, getConvertHandler(new ByteConvert(Byte.class)));
        convertMap.put(byte.class, getConvertHandler(new ByteConvert(Byte.class)));
        convertMap.put(Short.class, getConvertHandler(new ShortConvert(Short.class)));
        convertMap.put(short.class, getConvertHandler(new ShortConvert(Short.class)));
        convertMap.put(Date.class, getConvertHandler(new DateConvert(Date.class)));
        convertMap.put(Map.class, getConvertHandler(new MapConvert(HashMap.class)));
        convertMap.put(Collection.class, getConvertHandler(new CollectionConvert(Collection.class)));
        convertMap.put(List.class, getConvertHandler(new ListConvert(ArrayList.class)));
        convertMap.put(Set.class, getConvertHandler(new SetConvert(HashSet.class)));
        return convertMap;
    }

    // 获取自定义的类型转换器
    public Map<Class, ConvertHandler> getCustomConvertMap() {
        final HashMap<Class, ConvertHandler> convertHandlerHashMap = new HashMap<>();
        final ApplicationContext context = obtainApplicationContext();
        final String[] names = BeanFactoryUtils.beanNamesForAnnotationIncludingAncestors(context, ControllerAdvice.class);
        for (String name : names) {
            final Class<?> type = context.getType(name);
            final Method[] methods = type.getDeclaredMethods();
            for (Method method : methods) {
                if (AnnotatedElementUtils.hasAnnotation(method, ConvertType.class)) {
                    final ConvertType convertType = AnnotatedElementUtils.findMergedAnnotation(method, ConvertType.class);
                    convertHandlerHashMap.put(convertType.value(), new ConvertHandler(context.getBean(name), method));
                }
            }
        }
        return convertHandlerHashMap;
    }

    // 获取对应类型转换器的ConvertHandler
    protected ConvertHandler getConvertHandler(Convert convert) {
        try {
            final Method method = convert.getClass().getDeclaredMethod("convert", Object.class);
            return new ConvertHandler(convert, method);
        } catch (NoSuchMethodException e) {
            e.printStackTrace();
        }
        return null;
    }

    // 获取默认的返回值处理器
    public List<HandlerMethodReturnValueHandler> getDefaultMethodReturnValueHandler() {
        final ArrayList<HandlerMethodReturnValueHandler> handlerMethodReturnValueHandlers = new ArrayList<>();
        handlerMethodReturnValueHandlers.add(new RequestResponseBodyMethodReturnValueHandler());
        handlerMethodReturnValueHandlers.add(new PrimitiveResponseMethodReturnValueHandler());
        return handlerMethodReturnValueHandlers;
    }
}

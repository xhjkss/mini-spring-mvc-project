package com.xhj.springmvc.framework.handler;

import com.xhj.springmvc.framework.convert.CompositeConvert;
import com.xhj.springmvc.framework.exception.NotFoundException;
import com.xhj.springmvc.framework.handler.argument.CompositeHandlerMethodArgumentResolver;
import com.xhj.springmvc.framework.handler.returnvalue.CompositeHandlerMethodReturnValueHandler;
import com.xhj.springmvc.framework.support.ServletWebRequest;
import org.springframework.core.DefaultParameterNameDiscoverer;
import org.springframework.core.MethodParameter;
import org.springframework.core.ParameterNameDiscoverer;

import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/**
 * ServletInvocableHandlerMethod
 *
 * @author XJks
 * @description 用于执行HandlerMethod, 也会保存执行HandlerMethod的基础组件
 */

public class ServletInvocableHandlerMethod extends HandlerMethod {

    private HandlerMethod handlerMethod;

    private CompositeHandlerMethodArgumentResolver compositeHandlerMethodArgumentResolver = new CompositeHandlerMethodArgumentResolver();

    private CompositeConvert compositeConvert = new CompositeConvert();

    private CompositeHandlerMethodReturnValueHandler compositeHandlerMethodReturnValueHandler = new CompositeHandlerMethodReturnValueHandler();

    // TODO:用于处理方法执行过程中抛出的异常，其中Key是异常类型，Value是处理该异常的方法
    private Map<Class, ExceptionHandlerMethod> exceptionHandlerMethodMap = new HashMap<>();

    // TODO:用于发现方法和构造函数的参数名称
    private ParameterNameDiscoverer parameterNameDiscoverer = new DefaultParameterNameDiscoverer();

    public ServletInvocableHandlerMethod() {

    }

    public ServletInvocableHandlerMethod(Object bean, Method method) {
        super(bean, method);
    }

    public void setHandlerMethod(HandlerMethod handlerMethod) {
        this.handlerMethod = handlerMethod;
    }

    public void setCompositeHandlerMethodArgumentResolver(CompositeHandlerMethodArgumentResolver compositeHandlerMethodArgumentResolver) {
        this.compositeHandlerMethodArgumentResolver = compositeHandlerMethodArgumentResolver;
    }

    public void setCompositeHandlerMethodReturnValueHandler(CompositeHandlerMethodReturnValueHandler compositeHandlerMethodReturnValueHandler) {
        this.compositeHandlerMethodReturnValueHandler = compositeHandlerMethodReturnValueHandler;
    }

    public void setCompositeConvert(CompositeConvert compositeConvert) {
        this.compositeConvert = compositeConvert;
    }

    public void setExceptionHandlerMethodMap(Map<Class, ExceptionHandlerMethod> exceptionHandlerMethodMap) {
        this.exceptionHandlerMethodMap = exceptionHandlerMethodMap;
    }

    public void invokeAndHandle(ServletWebRequest servletWebRequest, HandlerMethod handlerMethod, Object... providerArgs) throws Exception {
        // 1.获取参数
        final Object[] methodArguments = getMethodArguments(servletWebRequest, handlerMethod, providerArgs);
        // 2.执行
        final Object returnValue = doInvoke(methodArguments);
        // 3.选择返回值处理器，处理执行后的返回值
        this.compositeHandlerMethodReturnValueHandler.doInvoke(returnValue, handlerMethod.getMethod(), servletWebRequest);
    }

    public Object[] getMethodArguments(ServletWebRequest servletWebRequest, HandlerMethod handlerMethod, Object... providerArgs) throws Exception {
        final MethodParameter[] parameters = handlerMethod.getParameters();
        Object args[] = new Object[parameters.length];
        for (int i = 0; i < parameters.length; i++) {
            final MethodParameter parameter = parameters[i];
            // TODO:初始化参数名称发现器，用于发现参数名称
            parameter.initParameterNameDiscovery(parameterNameDiscoverer);
            args[i] = findProviderArgs(parameter, providerArgs);
            if (args[i] != null) {
                continue;
            }
            // 使用参数解析器解析参数
            if (this.compositeHandlerMethodArgumentResolver.supportsParameter(parameter)) {
                args[i] = this.compositeHandlerMethodArgumentResolver.resolveArgument(parameter, handlerMethod, servletWebRequest, this.compositeConvert);
            } else {
                throw new NotFoundException("没有参数解析器解析参数:" + parameter.getParameterType());
            }
        }
        return args;
    }

    private Object findProviderArgs(MethodParameter parameter, Object[] providerArgs) {
        final Class<?> parameterType = parameter.getParameterType();
        // 遍历参数列表，寻找是否包含需要的参数类型
        for (Object providerArg : providerArgs) {
            if (parameterType.isInstance(providerArg)) {
                return providerArg;
            }
        }
        return null;
    }

    public Object doInvoke(Object args[]) throws Exception {
        final Object returnValue = this.handlerMethod.getMethod().invoke(this.handlerMethod.getBean(), args);
        return returnValue;
    }
}

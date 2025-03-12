package com.xhj.springmvc.framework.handler;

import org.springframework.beans.factory.BeanFactoryUtils;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ApplicationObjectSupport;

import javax.servlet.http.HttpServletRequest;
import java.util.*;

/**
 * AbstractHandlerMethodMapping
 *
 * @author XJks
 * @description 抽象类的HandlerMapping映射器，TODO:ApplicationObjectSupport可以获取到spring容器
 */

public abstract class AbstractHandlerMethodMapping extends ApplicationObjectSupport implements HandlerMapping, InitializingBean {

    protected int order;

    protected MappingRegistry mappingRegistry = new MappingRegistry();

    protected void setOrder(int order) {
        this.order = order;
    }

    @Override
    public int getOrder() {
        return order;
    }

    // 找到所有的HandlerMethod
    @Override
    public void afterPropertiesSet() throws Exception {
        initHandlerMethod();
    }

    private void initHandlerMethod() throws Exception {
        // 获取所有bean
        final ApplicationContext context = obtainApplicationContext();
        final String[] names = BeanFactoryUtils.beanNamesForTypeIncludingAncestors(context, Object.class);
        for (String name : names) {
            // 拿到当前Class
            Class type = null;
            try {
                type = context.getType(name);
            } catch (Exception e) {
                e.printStackTrace();
            }
            // 判断是否是一个handler -> 交给子类
            if (type != null && isHandler(type)) {
                // 找到这个bean当中的所有HandlerMethod -> 交给子类
                detectHandlerMethod(name);
            }
        }

    }

    protected void registerMappings(List<HandlerMethod> handlerMethods) throws Exception {
        for (HandlerMethod handlerMethod : handlerMethods) {
            mappingRegistry.register(handlerMethod);
        }
    }

    protected void registerMapping(HandlerMethod handlerMethod) throws Exception {
        mappingRegistry.register(handlerMethod);
    }

    /**
     * 判断是否是一个handler
     */
    protected abstract boolean isHandler(Class type);

    /**
     * 找到这个bean当中的所有HandlerMethod
     *
     * @param name
     * @throws Exception
     */
    protected abstract void detectHandlerMethod(String name) throws Exception;

    /**
     * 根据请求找到对应的HandlerMethod
     *
     * @param request
     * @return
     * @throws Exception
     */
    protected abstract HandlerMethod getHandlerInternal(HttpServletRequest request) throws Exception;

    // 将请求路径与HandlerMethod的映射关系进行注册
    class MappingRegistry {

        // 精确路径
        Map<String, Set<HandlerMethod>> accuratePathHandlerMethodMap = new HashMap<>();

        // 模糊路径
        Map<String, Set<HandlerMethod>> fuzzyPathHandlerMethodMap = new HashMap<>();


        public void register(HandlerMethod handlerMethod) throws Exception {
            // 获取请求路径
            String path = handlerMethod.getPath();
            if (path.contains("{") && path.contains("}")) {
                //TODO:替换后的效果为/order/get/{id} -> /order/get/(\\w+)，可以存储正则表达式，方便只会读取数据
                path = path.replaceAll("\\{\\w+\\}", "(\\\\w+)");
                register(fuzzyPathHandlerMethodMap, path, handlerMethod);
            } else {
                // 根据请求路径的不同分别保存HandlerMethod
                register(accuratePathHandlerMethodMap, path, handlerMethod);
            }
        }

        private void register(Map<String, Set<HandlerMethod>> pathHandlerMethodMap, String path, HandlerMethod handlerMethod) throws Exception {
            // 存在,可能请求类型一样 重复了
            if (pathHandlerMethodMap.containsKey(path) && pathHandlerMethodMap.get(path).contains(handlerMethod)) {
                throw new RuntimeException(Arrays.toString(handlerMethod.getRequestMethods()) + handlerMethod.getPath() + "HandlerMethod相同");
            }
            if (!pathHandlerMethodMap.containsKey(path)) {
                pathHandlerMethodMap.put(path, new HashSet<>());
            }
            pathHandlerMethodMap.get(path).add(handlerMethod);
        }

        public Map<String, Set<HandlerMethod>> getAccuratePathHandlerMethodMap() {
            return accuratePathHandlerMethodMap;
        }

        public Map<String, Set<HandlerMethod>> getFuzzyPathHandlerMethodMap() {
            return fuzzyPathHandlerMethodMap;
        }
    }
}
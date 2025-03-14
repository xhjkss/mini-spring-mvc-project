package com.xhj.springmvc.framework.handler.mapping;

import com.xhj.springmvc.framework.constant.RequestMethod;
import com.xhj.springmvc.framework.exception.HttpRequestMethodNotSupportException;
import com.xhj.springmvc.framework.handler.HandlerExecutionChain;
import com.xhj.springmvc.framework.handler.HandlerMethod;
import com.xhj.springmvc.framework.handler.interceptor.HandlerInterceptor;
import com.xhj.springmvc.framework.handler.interceptor.MappedInterceptor;
import org.springframework.beans.factory.BeanFactoryUtils;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ApplicationObjectSupport;
import org.springframework.util.ObjectUtils;

import javax.servlet.http.HttpServletRequest;
import java.util.*;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

/**
 * AbstractHandlerMethodMapping
 *
 * @author XJks
 * @description 抽象类的HandlerMapping映射器，TODO:ApplicationObjectSupport可以获取到spring容器
 */

public abstract class AbstractHandlerMethodMapping extends ApplicationObjectSupport implements HandlerMapping, InitializingBean {

    protected int order;

    // 将请求路径与HandlerMethod的映射关系进行注册
    protected MappingRegistry mappingRegistry = new MappingRegistry();

    // 拦截器链
    private List<HandlerInterceptor> handlerInterceptors = new ArrayList<>();

    public void setOrder(int order) {
        this.order = order;
    }

    @Override
    public int getOrder() {
        return order;
    }

    public void addHandlerInterceptors(List<? extends HandlerInterceptor> handlerInterceptors) {
        this.handlerInterceptors.addAll(handlerInterceptors);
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


    @Override
    public HandlerExecutionChain getHandlerExecutionChain(HttpServletRequest request) throws Exception {
        final HandlerMethod handlerMethod = getHandlerInternal(request);
        if (ObjectUtils.isEmpty(handlerMethod)) {
            return null;
        }
        final HandlerExecutionChain executionChain = new HandlerExecutionChain(handlerMethod);
        executionChain.setInterceptors(handlerInterceptors);
        return executionChain;
    }

    protected HandlerMethod lookupHandlerMethod(HttpServletRequest request) throws Exception {
        // 1.获取请求路径 请求类型
        HandlerMethod handlerMethod = null;
        final String requestPath = request.getRequestURI();
        final Map<String, Set<HandlerMethod>> accuratePathHandlerMethodMap = mappingRegistry.getAccuratePathHandlerMethodMap();
        final Map<String, Set<HandlerMethod>> fuzzyPathHandlerMethodMap = mappingRegistry.getFuzzyPathHandlerMethodMap();

        // 2.精确匹配当中如果没有则说明在模糊匹配,需要遍历模糊匹配的key来进行正则表达式查找
        boolean flag = false;
        if (!accuratePathHandlerMethodMap.containsKey(requestPath)) {
            // 遍历模糊匹配
            Set<String> paths = fuzzyPathHandlerMethodMap.keySet();

            // 对路径进行排序
            paths = paths.stream().sorted((o1, o2) -> -(o1.compareTo(o2))).collect(Collectors.toCollection(LinkedHashSet::new));

            // 可能后面能匹配上
            for (String path : paths) {
                // 能匹配成功则还需要匹配请求类型
                // 一旦匹配到，则直接返回
                if (Pattern.compile(path).matcher(requestPath).matches()) {
                    flag = true;
                    Set<HandlerMethod> handlerMethods = fuzzyPathHandlerMethodMap.get(path);
                    handlerMethod = getHandlerMethodInCandidatesByRequestType(handlerMethods, request);
                    if (!ObjectUtils.isEmpty(handlerMethod)) {
                        return handlerMethod;
                    }
                }
            }
        } else {
            // 3.精确匹配直接查找
            flag = true;
            handlerMethod = getHandlerMethodInCandidatesByRequestType(accuratePathHandlerMethodMap.get(requestPath), request);
            if (!ObjectUtils.isEmpty(handlerMethod)) {
                return handlerMethod;
            }
        }

        if (flag) {
            // 请求类型不匹配
            throw new HttpRequestMethodNotSupportException(requestPath + "请求类型不匹配");
        }

        // 404
        return null;
    }

    protected HandlerMethod getHandlerMethodInCandidatesByRequestType(Set<HandlerMethod> handlerMethods, HttpServletRequest request) throws Exception {
        final String requestMethod = request.getMethod();
        for (HandlerMethod handlerMethod : handlerMethods) {
            // RequestMapping 接受任意请求
            // GetMapping 接受get
            // DeleteMapping 接受delete
            // PostMapping 接受post
            for (RequestMethod method : handlerMethod.getRequestMethods()) {
                if (method.name().equals(requestMethod)) {
                    return handlerMethod;
                }
            }
        }
        return null;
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
                throw new HttpRequestMethodNotSupportException(Arrays.toString(handlerMethod.getRequestMethods()) + handlerMethod.getPath() + "HandlerMethod相同");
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
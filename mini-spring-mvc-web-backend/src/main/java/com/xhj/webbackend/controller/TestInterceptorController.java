package com.xhj.webbackend.controller;

import com.xhj.springmvc.framework.annotation.RequestMapping;
import org.springframework.stereotype.Controller;

/**
 * TestInterceptorController
 *
 * @author XJks
 * @description 测试拦截器
 */

@RequestMapping("/test/interceptor")
@Controller
public class TestInterceptorController {

    @RequestMapping("/IncludePatterns/1")
    public String IncludePatterns1() {
        System.out.println("IncludePatterns:拦截器对/test/interceptor/IncludePatterns/**进行拦截");
        return "IncludePatterns1";
    }

    @RequestMapping("/ExcludePatterns/1")
    public String ExcludePatterns1() {
        System.out.println("IncludePatterns:拦截器对/test/interceptor/IncludePatterns/**不进行拦截");
        return "ExcludePatterns1";
    }
}

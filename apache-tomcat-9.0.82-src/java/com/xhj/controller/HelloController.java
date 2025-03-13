package com.xhj.controller;

import com.xhj.springmvc.framework.annotation.DeleteMapping;
import com.xhj.springmvc.framework.annotation.GetMapping;
import com.xhj.springmvc.framework.annotation.PostMapping;
import com.xhj.springmvc.framework.annotation.RequestMapping;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Controller;

/**
 * HelloController
 *
 * @author XJks
 * @description HelloController
 */
@RequestMapping("/hello")
@Controller
public class HelloController {
    @RequestMapping("/1")
    public String hello1() {
        return "hello1";
    }

    @GetMapping("/2")
    public String hello2() {
        return "hello2";
    }

    @PostMapping("/3")
    public String hello3() {
        return "hello3";
    }

    @DeleteMapping("/4")
    public String hello4() {
        return "hello4";
    }

    @RequestMapping("/get")
    public String hello5() {
        return "hello5";
    }

    @RequestMapping("/get/{id}")
    public String hello6() {
        return "hello6";
    }

    @RequestMapping("/get/{id}/name")
    public String hello7() {
        return "hello7";
    }

    @RequestMapping("/get/{id}/{name}")
    public String hello8() {
        return "hello8";
    }
}

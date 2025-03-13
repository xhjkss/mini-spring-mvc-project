package com.xhj.controller;

import com.xhj.entity.User;
import com.xhj.springmvc.framework.annotation.*;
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

    @RequestMapping("/getName")
    public String getName(String name) {
        System.out.println(name);
        return name;
    }

    @RequestMapping("/getUser")
    public String getUser(@RequestBody User user) {
        System.out.println(user);
        return user.toString();
    }
}

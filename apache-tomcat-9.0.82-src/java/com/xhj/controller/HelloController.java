package com.xhj.controller;

import com.xhj.entity.User;
import com.xhj.exception.CustomException;
import com.xhj.springmvc.framework.annotation.*;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Controller;

import javax.websocket.server.PathParam;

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
    public String hello6(@PathVariable String id) {
        System.out.println(id);
        return id;
    }

    @RequestMapping("/get/{id}/name")
    public String hello7(@PathVariable String id) {
        System.out.println(id);
        return id;
    }

    @RequestMapping("/get/{id}/{name}")
    public String hello8(@PathVariable String id, @PathVariable String name) {
        String str = id + "-" + name;
        System.out.println(str);
        return str;
    }

    @RequestMapping("/getPathVariableAndRequestParam/{id}")
    @ResponseBody
    public String getPathVariableAndRequestParam(@PathVariable String id, @PathParam("name") String name) {
        String str = id + "-" + name;
        System.out.println(str);
        return str;
    }

    @RequestMapping("/getName")
    public String getName(String name) {
        System.out.println(name);
        return name;
    }

    @RequestMapping("/getUser")
    @ResponseBody
    public User getUser(@RequestBody User user) {
        System.out.println(user);
        return user;
    }

    @RequestMapping("/getInteger")
    public Integer getInteger(Integer num) {
        System.out.println(num);
        return num;
    }

    @RequestMapping("/getFloat")
    public Float getFloat(Float num) {
        System.out.println(num);
        return num;
    }

    @RequestMapping("/getLong")
    public Long getLong(Long num) {
        System.out.println(num);
        return num;
    }

    @RequestMapping("/getBoolean")
    public Boolean getBoolean(Boolean num) {
        System.out.println(num);
        return num;
    }

    @RequestMapping("/getByte")
    public Byte getByte(Byte num) {
        System.out.println(num);
        return num;
    }

    @RequestMapping("/getShort")
    public Short getShort(Short num) {
        System.out.println(num);
        return num;
    }

    @RequestMapping("/getDouble")
    public Double getDouble(Double num) {
        System.out.println(num);
        return num;
    }

    @RequestMapping("/getException")
    public String getException() throws CustomException {
        throw new CustomException("自定义异常");
    }
}

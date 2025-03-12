package com.xhj.springmvc.framework;

import org.springframework.context.ApplicationContext;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * DispatcherServlet
 *
 * @author XJks
 * @description 前控制器，用于接收请求，调用相应的控制器处理请求
 */

public class DispatcherServlet extends BaseHttpServlet {

    public DispatcherServlet(ApplicationContext webApplicationContext) {
        super(webApplicationContext);
    }

    @Override
    protected void onRefresh(ApplicationContext webApplicationContext) {

    }

    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        System.out.println("DispatcherServlet service");
    }
}

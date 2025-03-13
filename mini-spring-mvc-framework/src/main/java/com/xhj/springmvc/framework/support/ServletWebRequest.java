package com.xhj.springmvc.framework.support;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * ServletWebRequest
 *
 * @author XJks
 * @description 框架内部使用的web请求对象
 */

public class ServletWebRequest {

    final HttpServletRequest request;

    final HttpServletResponse response;

    public ServletWebRequest(HttpServletRequest request, HttpServletResponse response) {
        this.request = request;
        this.response = response;
    }

    public HttpServletResponse getResponse() {
        return response;
    }

    public HttpServletRequest getRequest() {
        return request;
    }
}

package com.xhj.springmvc.framework.handler.argument;

import com.xhj.springmvc.framework.convert.CompositeConvert;
import com.xhj.springmvc.framework.handler.HandlerMethod;
import com.xhj.springmvc.framework.multipart.MultipartFile;
import com.xhj.springmvc.framework.multipart.StandardMultipartFile;
import com.xhj.springmvc.framework.support.ServletWebRequest;
import org.springframework.core.MethodParameter;
import org.springframework.util.ObjectUtils;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.Part;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/**
 * RequestPartMethodArgumentResolver
 *
 * @author XJks
 * @description 文件上传解析器
 */

public class RequestPartMethodArgumentResolver implements HandlerMethodArgumentResolver{
    @Override
    public boolean supportsParameter(MethodParameter parameter) {
        return isMultipartFile(parameter);
    }

    @Override
    public Object resolveArgument(MethodParameter parameter, HandlerMethod handlerMethod, ServletWebRequest servletWebRequest, CompositeConvert compositeConvert) throws Exception {
        // 拿到当前参数的名称
        final String parameterName = parameter.getParameterName();

        // 获取文件
        final HttpServletRequest request = servletWebRequest.getRequest();
        final Collection<Part> parts = request.getParts();
        final ArrayList<MultipartFile> files = new ArrayList<>();
        for (Part part : parts) {
            if (parameterName.equals(part.getName())) {
                if (!ObjectUtils.isEmpty(part)){
                    final StandardMultipartFile standardMultipartFile = new StandardMultipartFile(part, part.getSubmittedFileName());
                    files.add(standardMultipartFile);
                }
            }
        }
        final Class<?> parameterType = parameter.getParameterType();
        if (parameterType == MultipartFile.class) {
            return files.get(0);
        }else if (parameterType == List.class || parameterType == Collection.class){
            return files;
        }else if (parameterType.isArray()){
            return files.toArray(new MultipartFile[files.size()]);
        }
        return null;
    }

    public static boolean isMultipartFile(MethodParameter parameter) {
        final Class<?> parameterType = parameter.getParameterType();
        if (parameterType == MultipartFile.class) {
            return true;
        }

        if (parameterType == List.class || parameterType == Collection.class) {
            // 获取集合中的泛型是否是MultipartFile []
            final Type genericParameterType = parameter.getGenericParameterType();
            ParameterizedType type = (ParameterizedType) genericParameterType;

            if (type.getActualTypeArguments()[0] == MultipartFile.class) {
                return true;
            }
        }

        if (parameterType.isArray() && parameterType.getComponentType() == MultipartFile.class) {
            return true;
        }
        return false;
    }
}
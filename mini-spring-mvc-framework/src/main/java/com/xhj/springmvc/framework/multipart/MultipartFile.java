package com.xhj.springmvc.framework.multipart;

import org.springframework.core.io.InputStreamSource;
import org.springframework.util.FileCopyUtils;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * MultipartFile
 *
 * @author XJks
 * @description 在分段请求中收到的已上传文件的表示形式
 */

public interface MultipartFile extends InputStreamSource {

    /**
     * 获取文件名
     *
     * @return
     */
    String getName();

    /**
     * 获取原始文件名
     *
     * @return
     */
    String getOriginalFilename();

    /**
     * 获取ContentType
     *
     * @return
     */
    String getContentType();

    /**
     * 判断文件是否为空
     *
     * @return
     */
    boolean isEmpty();

    /**
     * 获取文件大小
     *
     * @return
     */
    long getSize();

    /**
     * 获取文件的byte数组
     *
     * @return
     * @throws IOException
     */
    byte[] getBytes() throws IOException;

    /**
     * 获取文件的输入流
     *
     * @return
     * @throws IOException
     */
    @Override
    InputStream getInputStream() throws IOException;

    /**
     * 将收到的文件传输到给定的目标文件
     *
     * @param dest
     * @throws IOException
     * @throws IllegalStateException
     */
    void transferTo(File dest) throws IOException, IllegalStateException;

    /**
     * 将收到的文件传输到给定的目标文件
     *
     * @param dest
     * @throws IOException
     * @throws IllegalStateException
     */
    default void transferTo(Path dest) throws IOException, IllegalStateException {
        FileCopyUtils.copy(getInputStream(), Files.newOutputStream(dest));
    }
}

package com.liuyanzhao.sens.blog.service;

/**
 * 博客服务接口
 * @author 言曌
 * @date 2023-05-03
 */
public interface BlogService {

    /**
     * 发表博客
     * @param userId 用户ID
     * @param title 博客标题
     * @param content 博客内容
     * @return 是否成功
     */
    boolean publishBlog(String userId, String title, String content);
}

package com.liuyanzhao.sens.blog.controller;

import com.liuyanzhao.sens.blog.service.BlogService;
import com.liuyanzhao.sens.common.vo.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

/**
 * 博客控制器
 * @author 言曌
 * @date 2023-05-03
 */
@RestController
@RequestMapping("/api/blog")
public class BlogController {

    @Autowired
    private BlogService blogService;

    /**
     * 发表博客
     * @param params 请求参数
     * @return 结果
     */
    @PostMapping("/publish")
    public Response<Map<String, Object>> publishBlog(@RequestBody Map<String, String> params) {
        String userId = params.get("userId");
        String title = params.get("title");
        String content = params.get("content");
        
        if (userId == null || userId.isEmpty()) {
            return Response.no("用户ID不能为空");
        }
        
        if (title == null || title.isEmpty()) {
            return Response.no("博客标题不能为空");
        }
        
        boolean success = blogService.publishBlog(userId, title, content);
        
        Map<String, Object> result = new HashMap<>();
        result.put("success", success);
        
        if (success) {
            result.put("message", "发表博客成功，已自动获得积分");
        } else {
            result.put("message", "发表博客失败");
        }
        
        return Response.yes(result);
    }
}

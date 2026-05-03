package com.liuyanzhao.sens.blog.client;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import javax.annotation.PostConstruct;
import java.util.HashMap;
import java.util.Map;

/**
 * 积分服务客户端
 * 用于调用虚拟资产服务的API
 * @author 言曌
 * @date 2023-05-03
 */
@Component
public class PointServiceClient {

    @Value("${point.service.url:http://localhost:8090}")
    private String pointServiceUrl;

    private RestTemplate restTemplate;

    @PostConstruct
    public void init() {
        this.restTemplate = new RestTemplate();
    }

    /**
     * 发表博客获得积分
     * @param userId 用户ID
     * @param blogId 博客ID
     * @param blogTitle 博客标题
     * @return 是否成功
     */
    public boolean earnPointsFromBlog(String userId, String blogId, String blogTitle) {
        try {
            String url = pointServiceUrl + "/api/points/earn/blog";
            
            Map<String, String> params = new HashMap<>();
            params.put("userId", userId);
            params.put("blogId", blogId);
            params.put("blogTitle", blogTitle);
            
            Map<String, Object> result = restTemplate.postForObject(url, params, Map.class);
            
            if (result != null && result.containsKey("data")) {
                Map<String, Object> data = (Map<String, Object>) result.get("data");
                return data != null && Boolean.TRUE.equals(data.get("success"));
            }
            
            return false;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}

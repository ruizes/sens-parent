package com.liuyanzhao.sens.music.client;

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
     * 评论音乐获得积分
     * @param userId 用户ID
     * @param musicId 音乐ID
     * @param musicName 音乐名称
     * @return 是否成功
     */
    public boolean earnPointsFromMusicComment(String userId, String musicId, String musicName) {
        try {
            String url = pointServiceUrl + "/api/points/earn/music-comment";
            
            Map<String, String> params = new HashMap<>();
            params.put("userId", userId);
            params.put("musicId", musicId);
            params.put("musicName", musicName);
            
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

package com.liuyanzhao.sens.mall.client;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import javax.annotation.PostConstruct;
import java.math.BigDecimal;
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
     * 完成交易获得积分
     * @param userId 用户ID
     * @param orderId 订单ID
     * @param transactionAmount 交易金额
     * @return 是否成功
     */
    public boolean earnPointsFromTransaction(String userId, String orderId, BigDecimal transactionAmount) {
        try {
            String url = pointServiceUrl + "/api/points/earn/transaction";
            
            Map<String, Object> params = new HashMap<>();
            params.put("userId", userId);
            params.put("orderId", orderId);
            params.put("transactionAmount", transactionAmount);
            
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

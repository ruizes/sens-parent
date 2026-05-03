package com.liuyanzhao.sens.mall.controller;

import com.liuyanzhao.sens.mall.service.MallService;
import com.liuyanzhao.sens.common.vo.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

/**
 * 商城控制器
 * @author 言曌
 * @date 2023-05-03
 */
@RestController
@RequestMapping("/api/mall")
public class MallController {

    @Autowired
    private MallService mallService;

    /**
     * 完成交易
     * @param params 请求参数
     * @return 结果
     */
    @PostMapping("/complete-transaction")
    public Response<Map<String, Object>> completeTransaction(@RequestBody Map<String, Object> params) {
        String userId = (String) params.get("userId");
        String orderId = (String) params.get("orderId");
        Object orderAmountObj = params.get("orderAmount");
        
        if (userId == null || userId.isEmpty()) {
            return Response.no("用户ID不能为空");
        }
        
        if (orderAmountObj == null) {
            return Response.no("订单金额不能为空");
        }
        
        BigDecimal orderAmount;
        try {
            if (orderAmountObj instanceof BigDecimal) {
                orderAmount = (BigDecimal) orderAmountObj;
            } else if (orderAmountObj instanceof Number) {
                orderAmount = new BigDecimal(orderAmountObj.toString());
            } else {
                orderAmount = new BigDecimal(orderAmountObj.toString());
            }
        } catch (Exception e) {
            return Response.no("订单金额格式不正确");
        }
        
        if (orderAmount.compareTo(BigDecimal.ZERO) <= 0) {
            return Response.no("订单金额必须大于0");
        }
        
        boolean success = mallService.completeTransaction(userId, orderId, orderAmount);
        
        Map<String, Object> result = new HashMap<>();
        result.put("success", success);
        
        if (success) {
            // 计算获得的积分（交易金额的1%）
            BigDecimal earnedPoints = orderAmount.multiply(new BigDecimal("0.01")).setScale(0, BigDecimal.ROUND_DOWN);
            result.put("message", "完成交易成功，已自动获得积分");
            result.put("earnedPoints", earnedPoints);
            result.put("orderAmount", orderAmount);
        } else {
            result.put("message", "完成交易失败");
        }
        
        return Response.yes(result);
    }
}

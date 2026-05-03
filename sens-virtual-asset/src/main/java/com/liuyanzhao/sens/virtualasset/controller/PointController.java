package com.liuyanzhao.sens.virtualasset.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.liuyanzhao.sens.common.vo.Response;
import com.liuyanzhao.sens.virtualasset.entity.PointTransaction;
import com.liuyanzhao.sens.virtualasset.entity.UserPointAccount;
import com.liuyanzhao.sens.virtualasset.service.PointService;
import com.liuyanzhao.sens.virtualasset.service.PointTransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

/**
 * 积分API控制器
 * @author 言曌
 * @date 2023-05-03
 */
@RestController
@RequestMapping("/api/points")
public class PointController {

    @Autowired
    private PointService pointService;

    @Autowired
    private PointTransactionService pointTransactionService;

    /**
     * 获取用户积分账户信息
     * @param userId 用户ID
     * @return 积分账户信息
     */
    @GetMapping("/account/{userId}")
    public Response<UserPointAccount> getUserPointAccount(@PathVariable String userId) {
        UserPointAccount account = pointService.getUserPointAccount(userId);
        return Response.yes(account);
    }

    /**
     * 发表博客获得积分
     * @param params 参数
     * @return 结果
     */
    @PostMapping("/earn/blog")
    public Response<Map<String, Object>> earnPointsFromBlog(@RequestBody Map<String, String> params) {
        String userId = params.get("userId");
        String blogId = params.get("blogId");
        String blogTitle = params.get("blogTitle");
        
        boolean success = pointService.earnPointsFromBlog(userId, blogId, blogTitle);
        
        Map<String, Object> result = new HashMap<>();
        result.put("success", success);
        if (success) {
            UserPointAccount account = pointService.getUserPointAccount(userId);
            result.put("points", account.getAvailablePoints());
            result.put("message", "发表博客成功获得积分");
        } else {
            result.put("message", "获得积分失败");
        }
        
        return Response.yes(result);
    }

    /**
     * 评论音乐获得积分
     * @param params 参数
     * @return 结果
     */
    @PostMapping("/earn/music-comment")
    public Response<Map<String, Object>> earnPointsFromMusicComment(@RequestBody Map<String, String> params) {
        String userId = params.get("userId");
        String musicId = params.get("musicId");
        String musicName = params.get("musicName");
        
        boolean success = pointService.earnPointsFromMusicComment(userId, musicId, musicName);
        
        Map<String, Object> result = new HashMap<>();
        result.put("success", success);
        if (success) {
            UserPointAccount account = pointService.getUserPointAccount(userId);
            result.put("points", account.getAvailablePoints());
            result.put("message", "评论音乐成功获得积分");
        } else {
            result.put("message", "获得积分失败");
        }
        
        return Response.yes(result);
    }

    /**
     * 完成交易获得积分
     * @param params 参数
     * @return 结果
     */
    @PostMapping("/earn/transaction")
    public Response<Map<String, Object>> earnPointsFromTransaction(@RequestBody Map<String, Object> params) {
        String userId = (String) params.get("userId");
        String orderId = (String) params.get("orderId");
        BigDecimal transactionAmount = new BigDecimal(params.get("transactionAmount").toString());
        
        boolean success = pointService.earnPointsFromTransaction(userId, orderId, transactionAmount);
        
        Map<String, Object> result = new HashMap<>();
        result.put("success", success);
        if (success) {
            UserPointAccount account = pointService.getUserPointAccount(userId);
            result.put("points", account.getAvailablePoints());
            result.put("message", "完成交易成功获得积分");
        } else {
            result.put("message", "获得积分失败");
        }
        
        return Response.yes(result);
    }

    /**
     * 商城抵扣现金
     * @param params 参数
     * @return 结果
     */
    @PostMapping("/use/mall-deduction")
    public Response<Map<String, Object>> usePointsForMallDeduction(@RequestBody Map<String, Object> params) {
        String userId = (String) params.get("userId");
        String orderId = (String) params.get("orderId");
        BigDecimal cashAmount = new BigDecimal(params.get("cashAmount").toString());
        
        // 检查积分是否足够
        BigDecimal requiredPoints = pointService.cashToPoints(cashAmount);
        if (!pointService.hasEnoughPoints(userId, requiredPoints)) {
            Map<String, Object> result = new HashMap<>();
            result.put("success", false);
            result.put("message", "积分不足");
            result.put("requiredPoints", requiredPoints);
            result.put("availablePoints", pointService.getUserPointAccount(userId).getAvailablePoints());
            return Response.yes(result);
        }
        
        boolean success = pointService.usePointsForMallDeduction(userId, orderId, cashAmount);
        
        Map<String, Object> result = new HashMap<>();
        result.put("success", success);
        if (success) {
            UserPointAccount account = pointService.getUserPointAccount(userId);
            result.put("points", account.getAvailablePoints());
            result.put("deductedPoints", requiredPoints);
            result.put("message", "使用积分抵扣现金成功");
        } else {
            result.put("message", "使用积分失败");
        }
        
        return Response.yes(result);
    }

    /**
     * 兑换音乐VIP会员
     * @param params 参数
     * @return 结果
     */
    @PostMapping("/use/exchange-vip")
    public Response<Map<String, Object>> usePointsForVip(@RequestBody Map<String, String> params) {
        String userId = params.get("userId");
        String vipType = params.get("vipType");
        
        boolean success = pointService.usePointsForVip(userId, vipType);
        
        Map<String, Object> result = new HashMap<>();
        result.put("success", success);
        if (success) {
            UserPointAccount account = pointService.getUserPointAccount(userId);
            result.put("points", account.getAvailablePoints());
            result.put("message", "兑换音乐VIP会员成功");
        } else {
            result.put("message", "兑换失败，积分不足或VIP类型错误");
        }
        
        return Response.yes(result);
    }

    /**
     * 购买论坛特殊徽章
     * @param params 参数
     * @return 结果
     */
    @PostMapping("/use/purchase-badge")
    public Response<Map<String, Object>> usePointsForBadge(@RequestBody Map<String, String> params) {
        String userId = params.get("userId");
        String badgeId = params.get("badgeId");
        String badgeName = params.get("badgeName");
        
        boolean success = pointService.usePointsForBadge(userId, badgeId, badgeName);
        
        Map<String, Object> result = new HashMap<>();
        result.put("success", success);
        if (success) {
            UserPointAccount account = pointService.getUserPointAccount(userId);
            result.put("points", account.getAvailablePoints());
            result.put("message", "购买论坛特殊徽章成功");
        } else {
            result.put("message", "购买失败，积分不足");
        }
        
        return Response.yes(result);
    }

    /**
     * 获取用户交易记录
     * @param userId 用户ID
     * @param page 页码
     * @param size 每页数量
     * @return 交易记录
     */
    @GetMapping("/transactions/{userId}")
    public Response<Page<PointTransaction>> getUserTransactions(
            @PathVariable String userId,
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10") Integer size) {
        Page<PointTransaction> transactions = pointTransactionService.getByUserId(userId, page, size);
        return Response.yes(transactions);
    }

    /**
     * 积分转换为现金
     * @param points 积分
     * @return 现金金额
     */
    @GetMapping("/convert/to-cash")
    public Response<BigDecimal> pointsToCash(@RequestParam BigDecimal points) {
        BigDecimal cash = pointService.pointsToCash(points);
        return Response.yes(cash);
    }

    /**
     * 现金转换为积分
     * @param cash 现金
     * @return 积分
     */
    @GetMapping("/convert/to-points")
    public Response<BigDecimal> cashToPoints(@RequestParam BigDecimal cash) {
        BigDecimal points = pointService.cashToPoints(cash);
        return Response.yes(points);
    }
}

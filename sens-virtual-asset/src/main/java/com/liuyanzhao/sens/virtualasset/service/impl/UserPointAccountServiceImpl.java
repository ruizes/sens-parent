package com.liuyanzhao.sens.virtualasset.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.liuyanzhao.sens.virtualasset.entity.UserPointAccount;
import com.liuyanzhao.sens.virtualasset.mapper.UserPointAccountMapper;
import com.liuyanzhao.sens.virtualasset.service.UserPointAccountService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 用户积分账户服务实现类
 * @author 言曌
 * @date 2023-05-03
 */
@Service
public class UserPointAccountServiceImpl extends ServiceImpl<UserPointAccountMapper, UserPointAccount> implements UserPointAccountService {

    @Override
    public UserPointAccount getByUserId(String userId) {
        QueryWrapper<UserPointAccount> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("user_id", userId);
        UserPointAccount account = this.getOne(queryWrapper);
        
        // 如果账户不存在，创建一个新的
        if (account == null) {
            account = new UserPointAccount();
            account.setUserId(userId);
            account.setUserName("用户" + userId);
            account.setTotalPoints(BigDecimal.ZERO);
            account.setAvailablePoints(BigDecimal.ZERO);
            account.setFrozenPoints(BigDecimal.ZERO);
            account.setAccumulatedPoints(BigDecimal.ZERO);
            account.setConsumedPoints(BigDecimal.ZERO);
            account.setCreateTime(new Date());
            this.save(account);
        }
        
        return account;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean addPoints(String userId, BigDecimal points) {
        UserPointAccount account = this.getByUserId(userId);
        
        // 更新积分
        account.setAvailablePoints(account.getAvailablePoints().add(points));
        account.setTotalPoints(account.getTotalPoints().add(points));
        account.setAccumulatedPoints(account.getAccumulatedPoints().add(points));
        account.setUpdateTime(new Date());
        
        return this.updateById(account);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean deductPoints(String userId, BigDecimal points) {
        UserPointAccount account = this.getByUserId(userId);
        
        // 检查积分是否足够
        if (account.getAvailablePoints().compareTo(points) < 0) {
            return false;
        }
        
        // 更新积分
        account.setAvailablePoints(account.getAvailablePoints().subtract(points));
        account.setTotalPoints(account.getTotalPoints().subtract(points));
        account.setConsumedPoints(account.getConsumedPoints().add(points));
        account.setUpdateTime(new Date());
        
        return this.updateById(account);
    }

    @Override
    public boolean hasEnoughPoints(String userId, BigDecimal points) {
        UserPointAccount account = this.getByUserId(userId);
        return account.getAvailablePoints().compareTo(points) >= 0;
    }
}

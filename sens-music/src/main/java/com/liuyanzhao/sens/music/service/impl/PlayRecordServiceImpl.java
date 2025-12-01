package com.liuyanzhao.sens.music.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.liuyanzhao.sens.music.entity.PlayRecord;
import com.liuyanzhao.sens.music.mapper.PlayRecordMapper;
import com.liuyanzhao.sens.music.service.PlayRecordService;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 听歌记录Service实现类
 * @author 言曌
 * @date 2025/11/28 17:35
 */
@Service
public class PlayRecordServiceImpl extends ServiceImpl<PlayRecordMapper, PlayRecord> implements PlayRecordService {

    @Override
    public List<PlayRecord> getByUserId(Long userId) {
        QueryWrapper<PlayRecord> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("user_id", userId);
        queryWrapper.orderByDesc("create_time");
        return list(queryWrapper);
    }

    @Override
    public List<PlayRecord> getByUserIdAndTimeRange(Long userId, String startTime, String endTime) {
        QueryWrapper<PlayRecord> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("user_id", userId);
        queryWrapper.ge("play_time", startTime);
        queryWrapper.le("play_time", endTime);
        queryWrapper.orderByDesc("play_time");
        return list(queryWrapper);
    }

}

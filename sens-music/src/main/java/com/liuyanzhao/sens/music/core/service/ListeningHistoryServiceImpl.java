package com.liuyanzhao.sens.music.core.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.liuyanzhao.sens.music.api.entity.ListeningHistory;
import com.liuyanzhao.sens.music.api.service.ListeningHistoryService;
import com.liuyanzhao.sens.music.core.mapper.ListeningHistoryMapper;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

/**
 * 听歌记录Service实现类
 * @author 言曌
 * @date 2023-10-05 15:15
 */
@Service
public class ListeningHistoryServiceImpl extends ServiceImpl<ListeningHistoryMapper, ListeningHistory> implements ListeningHistoryService {

    @Override
    public List<ListeningHistory> getByUserId(String userId) {
        QueryWrapper<ListeningHistory> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("user_id", userId);
        queryWrapper.orderByDesc("play_time");
        return baseMapper.selectList(queryWrapper);
    }

    @Override
    public List<ListeningHistory> getByUserIdAndDateRange(String userId, String startDate, String endDate) {
        QueryWrapper<ListeningHistory> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("user_id", userId);
        queryWrapper.between("play_time", startDate, endDate);
        queryWrapper.orderByDesc("play_time");
        return baseMapper.selectList(queryWrapper);
    }

    @Override
    public void recordListeningHistory(String userId, String songId, Integer playDuration) {
        ListeningHistory listeningHistory = new ListeningHistory();
        listeningHistory.setUserId(userId);
        listeningHistory.setSongId(songId);
        listeningHistory.setPlayTime(new Date());
        listeningHistory.setPlayDuration(playDuration);
        listeningHistory.setCreateTime(new Date());
        listeningHistory.setUpdateTime(new Date());
        baseMapper.insert(listeningHistory);
    }

}
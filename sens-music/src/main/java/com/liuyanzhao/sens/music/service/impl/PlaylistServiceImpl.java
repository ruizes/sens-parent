package com.liuyanzhao.sens.music.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.liuyanzhao.sens.music.entity.Playlist;
import com.liuyanzhao.sens.music.mapper.PlaylistMapper;
import com.liuyanzhao.sens.music.service.PlaylistService;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 歌单Service实现类
 * @author 言曌
 * @date 2025/11/28 17:55
 */
@Service
public class PlaylistServiceImpl extends ServiceImpl<PlaylistMapper, Playlist> implements PlaylistService {

    @Override
    public List<Playlist> getByCreatorId(Long creatorId) {
        QueryWrapper<Playlist> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("creator_id", creatorId);
        queryWrapper.orderByDesc("create_time");
        return list(queryWrapper);
    }

    @Override
    public List<Playlist> getRecommendPlaylists() {
        QueryWrapper<Playlist> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("type", 1);
        queryWrapper.eq("status", 1);
        queryWrapper.orderByDesc("play_count");
        return list(queryWrapper);
    }

    @Override
    public List<Playlist> getAIGeneratedPlaylists(Long userId) {
        QueryWrapper<Playlist> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("type", 2);
        queryWrapper.eq("creator_id", userId);
        queryWrapper.eq("status", 1);
        queryWrapper.orderByDesc("create_time");
        return list(queryWrapper);
    }

}

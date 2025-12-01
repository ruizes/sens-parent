package com.liuyanzhao.sens.music.core.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.liuyanzhao.sens.music.api.entity.PlaylistSong;
import com.liuyanzhao.sens.music.api.service.PlaylistSongService;
import com.liuyanzhao.sens.music.core.mapper.PlaylistSongMapper;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 歌单歌曲关联Service实现类
 * @author 言曌
 * @date 2023-10-05 15:15
 */
@Service
public class PlaylistSongServiceImpl extends ServiceImpl<PlaylistSongMapper, PlaylistSong> implements PlaylistSongService {

    @Override
    public List<PlaylistSong> getByPlaylistId(Long playlistId) {
        QueryWrapper<PlaylistSong> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("playlist_id", playlistId);
        queryWrapper.orderByAsc("sort");
        return baseMapper.selectList(queryWrapper);
    }

    @Override
    public List<PlaylistSong> getBySongId(Long songId) {
        QueryWrapper<PlaylistSong> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("song_id", songId);
        return baseMapper.selectList(queryWrapper);
    }

}
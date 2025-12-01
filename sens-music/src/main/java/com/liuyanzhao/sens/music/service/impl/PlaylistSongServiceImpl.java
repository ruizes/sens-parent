package com.liuyanzhao.sens.music.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.liuyanzhao.sens.music.entity.PlaylistSong;
import com.liuyanzhao.sens.music.mapper.PlaylistSongMapper;
import com.liuyanzhao.sens.music.service.PlaylistSongService;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 歌单歌曲关联Service实现类
 * @author 言曌
 * @date 2025/11/28 18:05
 */
@Service
public class PlaylistSongServiceImpl extends ServiceImpl<PlaylistSongMapper, PlaylistSong> implements PlaylistSongService {

    @Override
    public List<PlaylistSong> getByPlaylistId(Long playlistId) {
        QueryWrapper<PlaylistSong> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("playlist_id", playlistId);
        queryWrapper.orderByAsc("sort_order");
        return list(queryWrapper);
    }

    @Override
    public List<PlaylistSong> getBySongId(Long songId) {
        QueryWrapper<PlaylistSong> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("song_id", songId);
        queryWrapper.orderByDesc("create_time");
        return list(queryWrapper);
    }

    @Override
    public boolean addSongToPlaylist(Long playlistId, Long songId) {
        // 检查歌曲是否已在歌单中
        QueryWrapper<PlaylistSong> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("playlist_id", playlistId);
        queryWrapper.eq("song_id", songId);
        if (count(queryWrapper) > 0) {
            return false;
        }

        // 获取歌单中歌曲的最大排序值
        queryWrapper.clear();
        queryWrapper.eq("playlist_id", playlistId);
        queryWrapper.select("max(sort_order) as max_sort");
        Integer maxSort = baseMapper.selectOne(queryWrapper).getMaxSort();
        maxSort = maxSort == null ? 0 : maxSort;

        // 添加歌曲到歌单
        PlaylistSong playlistSong = new PlaylistSong();
        playlistSong.setPlaylistId(playlistId);
        playlistSong.setSongId(songId);
        playlistSong.setSortOrder(maxSort + 1);
        return save(playlistSong);
    }

    @Override
    public boolean removeSongFromPlaylist(Long playlistId, Long songId) {
        QueryWrapper<PlaylistSong> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("playlist_id", playlistId);
        queryWrapper.eq("song_id", songId);
        return remove(queryWrapper);
    }

}

package com.liuyanzhao.sens.music.core.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.liuyanzhao.sens.music.api.entity.Playlist;
import com.liuyanzhao.sens.music.api.entity.PlaylistSong;
import com.liuyanzhao.sens.music.api.entity.Song;
import com.liuyanzhao.sens.music.api.service.PlaylistService;
import com.liuyanzhao.sens.music.api.service.PlaylistSongService;
import com.liuyanzhao.sens.music.api.service.SongService;
import com.liuyanzhao.sens.music.core.mapper.PlaylistMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * 歌单Service实现类
 * @author 言曌
 * @date 2023-10-05 15:15
 */
@Service
public class PlaylistServiceImpl extends ServiceImpl<PlaylistMapper, Playlist> implements PlaylistService {

    @Autowired
    private PlaylistSongService playlistSongService;

    @Autowired
    private SongService songService;

    @Override
    public List<Playlist> getByUserId(String userId) {
        QueryWrapper<Playlist> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("user_id", userId);
        queryWrapper.orderByDesc("create_time");
        return baseMapper.selectList(queryWrapper);
    }

    @Override
    public List<Playlist> getAiGeneratedByUserId(String userId) {
        QueryWrapper<Playlist> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("user_id", userId);
        queryWrapper.eq("is_ai_generated", true);
        queryWrapper.orderByDesc("create_time");
        return baseMapper.selectList(queryWrapper);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Playlist generateAiPlaylist(String userId) {
        // 1. 分析用户听歌记录，确定用户喜欢的曲风
        // 这里简化实现，随机选择一个曲风
        List<Song> allSongs = songService.list();
        if (allSongs.isEmpty()) {
            return null;
        }

        // 2. 创建新的AI歌单
        Playlist playlist = new Playlist();
        playlist.setUserId(userId);
        playlist.setName("AI推荐歌单 - " + new Date().toString().substring(0, 10));
        playlist.setDescription("根据您的听歌记录生成的个性化歌单");
        playlist.setCoverUrl("https://picsum.photos/seed/music" + new Random().nextInt(1000) + "/300/300.jpg");
        playlist.setSongCount(0);
        playlist.setIsPublic(false);
        playlist.setIsAiGenerated(true);
        playlist.setCreateTime(new Date());
        playlist.setUpdateTime(new Date());
        baseMapper.insert(playlist);

        // 3. 为歌单添加歌曲
        // 这里简化实现，随机选择10首歌曲
        Random random = new Random();
        int songCount = Math.min(10, allSongs.size());
        for (int i = 0; i < songCount; i++) {
            Song song = allSongs.get(random.nextInt(allSongs.size()));
            addSongToPlaylist(playlist.getId(), song.getId());
        }

        // 4. 更新歌单歌曲数量
        playlist.setSongCount(songCount);
        baseMapper.updateById(playlist);

        return playlist;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void addSongToPlaylist(String playlistId, String songId) {
        // 检查歌曲是否已经在歌单中
        QueryWrapper<PlaylistSong> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("playlist_id", playlistId);
        queryWrapper.eq("song_id", songId);
        List<PlaylistSong> existing = playlistSongService.list(queryWrapper);
        if (existing.isEmpty()) {
            PlaylistSong playlistSong = new PlaylistSong();
            playlistSong.setPlaylistId(playlistId);
            playlistSong.setSongId(songId);
            // 设置排序为当前歌单歌曲数量 + 1
            QueryWrapper<PlaylistSong> countWrapper = new QueryWrapper<>();
            countWrapper.eq("playlist_id", playlistId);
            int count = playlistSongService.count(countWrapper);
            playlistSong.setSort(count + 1);
            playlistSong.setCreateTime(new Date());
            playlistSong.setUpdateTime(new Date());
            playlistSongService.save(playlistSong);

            // 更新歌单歌曲数量
            Playlist playlist = baseMapper.selectById(playlistId);
            if (playlist != null) {
                playlist.setSongCount(count + 1);
                playlist.setUpdateTime(new Date());
                baseMapper.updateById(playlist);
            }
        }
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void removeSongFromPlaylist(String playlistId, String songId) {
        // 删除歌单歌曲关联
        QueryWrapper<PlaylistSong> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("playlist_id", playlistId);
        queryWrapper.eq("song_id", songId);
        playlistSongService.remove(queryWrapper);

        // 更新歌单歌曲数量
        QueryWrapper<PlaylistSong> countWrapper = new QueryWrapper<>();
        countWrapper.eq("playlist_id", playlistId);
        int count = playlistSongService.count(countWrapper);
        Playlist playlist = baseMapper.selectById(playlistId);
        if (playlist != null) {
            playlist.setSongCount(count);
            playlist.setUpdateTime(new Date());
            baseMapper.updateById(playlist);
        }

        // 更新剩余歌曲的排序
        QueryWrapper<PlaylistSong> sortWrapper = new QueryWrapper<>();
        sortWrapper.eq("playlist_id", playlistId);
        sortWrapper.orderByAsc("sort");
        List<PlaylistSong> playlistSongs = playlistSongService.list(sortWrapper);
        for (int i = 0; i < playlistSongs.size(); i++) {
            PlaylistSong playlistSong = playlistSongs.get(i);
            if (playlistSong.getSort() != i + 1) {
                playlistSong.setSort(i + 1);
                playlistSong.setUpdateTime(new Date());
                playlistSongService.updateById(playlistSong);
            }
        }
    }

}
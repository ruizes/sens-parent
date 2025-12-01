package com.liuyanzhao.sens.music.service.impl;

import com.liuyanzhao.sens.music.entity.MusicStyle;
import com.liuyanzhao.sens.music.entity.Playlist;
import com.liuyanzhao.sens.music.entity.Song;
import com.liuyanzhao.sens.music.service.AIMusicRecommendService;
import com.liuyanzhao.sens.music.service.PlayRecordService;
import com.liuyanzhao.sens.music.service.PlaylistService;
import com.liuyanzhao.sens.music.service.SongService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

/**
 * AI音乐推荐服务实现类
 * @author 言曌
 * @date 2025/11/28 18:20
 */
@Service
public class AIMusicRecommendServiceImpl implements AIMusicRecommendService {

    @Autowired
    private PlayRecordService playRecordService;

    @Autowired
    private SongService songService;

    @Autowired
    private PlaylistService playlistService;

    /**
     * 基于用户听歌记录进行AI曲风分类
     * @param userId 用户ID
     * @return 曲风分类结果，包含曲风ID和置信度
     */
    @Override
    public Map<Long, Double> classifyMusicStyleByUserId(Long userId) {
        // 模拟AI分类逻辑
        Map<Long, Double> styleConfidenceMap = new HashMap<>();
        
        // 假设用户喜欢流行音乐和摇滚音乐
        styleConfidenceMap.put(1L, 0.8); // 流行音乐，置信度80%
        styleConfidenceMap.put(2L, 0.6); // 摇滚音乐，置信度60%
        
        return styleConfidenceMap;
    }

    /**
     * 基于用户偏好自动生成歌单
     * @param userId 用户ID
     * @param playlistName 歌单名称
     * @return 生成的歌单
     */
    @Override
    public Playlist generatePlaylistByUserId(Long userId, String playlistName) {
        // 1. 获取用户的曲风偏好
        Map<Long, Double> styleConfidenceMap = classifyMusicStyleByUserId(userId);
        
        // 2. 选择置信度最高的曲风
        Long preferredStyleId = Collections.max(styleConfidenceMap.entrySet(), 
                Map.Entry.comparingByValue()).getKey();
        
        // 3. 根据偏好的曲风推荐歌曲
        List<Song> recommendedSongs = recommendSongsByStyleId(preferredStyleId, 20);
        
        // 4. 创建歌单
        Playlist playlist = new Playlist();
        playlist.setName(playlistName);
        playlist.setCreatorId(userId);
        playlist.setStyleId(preferredStyleId);
        playlist.setSongCount(recommendedSongs.size());
        playlist.setIsEnabled(true);
        
        // 5. 保存歌单
        playlistService.save(playlist);
        
        // TODO: 将推荐的歌曲添加到歌单中
        
        return playlist;
    }

    /**
     * 根据曲风推荐歌曲
     * @param styleId 曲风ID
     * @param limit 推荐歌曲数量
     * @return 推荐歌曲列表
     */
    @Override
    public List<Song> recommendSongsByStyleId(Long styleId, Integer limit) {
        // 模拟根据曲风推荐歌曲的逻辑
        List<Song> allSongs = songService.getByStyleId(styleId);
        
        // 随机选择limit首歌曲
        Collections.shuffle(allSongs);
        return allSongs.subList(0, Math.min(limit, allSongs.size()));
    }

    /**
     * 根据用户ID推荐相似歌曲
     * @param userId 用户ID
     * @param limit 推荐歌曲数量
     * @return 推荐歌曲列表
     */
    @Override
    public List<Song> recommendSimilarSongsByUserId(Long userId, Integer limit) {
        // 模拟根据用户推荐相似歌曲的逻辑
        List<Song> allSongs = songService.list();
        
        // 随机选择limit首歌曲
        Collections.shuffle(allSongs);
        return allSongs.subList(0, Math.min(limit, allSongs.size()));
    }
}

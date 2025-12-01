package com.liuyanzhao.sens.music.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.liuyanzhao.sens.music.entity.MusicStyle;
import com.liuyanzhao.sens.music.entity.Playlist;
import com.liuyanzhao.sens.music.entity.PlayRecord;
import com.liuyanzhao.sens.music.entity.Song;
import com.liuyanzhao.sens.music.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

/**
 * AI音乐推荐Service实现类
 * @author 言曌
 * @date 2025/11/28 18:15
 */
@Service
public class AIMusicRecommendServiceImpl implements AIMusicRecommendService {

    @Autowired
    private PlayRecordService playRecordService;

    @Autowired
    private SongService songService;

    @Autowired
    private MusicStyleService musicStyleService;

    @Autowired
    private PlaylistService playlistService;

    @Autowired
    private PlaylistSongService playlistSongService;

    @Override
    public Map<Long, Double> classifyMusicStyleByUserId(Long userId) {
        // 获取用户最近30天的听歌记录
        Calendar calendar = Calendar.getInstance();
        calendar.add(Calendar.DAY_OF_MONTH, -30);
        String startTime = calendar.getTime().toString();
        String endTime = new Date().toString();
        List<PlayRecord> playRecords = playRecordService.getByUserIdAndTimeRange(userId, startTime, endTime);

        // 统计用户听的每首歌的曲风
        Map<Long, Integer> styleCountMap = new HashMap<>();
        int totalPlayCount = 0;

        for (PlayRecord playRecord : playRecords) {
            Song song = songService.getById(playRecord.getSongId());
            if (song != null && song.getStyleId() != null) {
                Long styleId = song.getStyleId();
                styleCountMap.put(styleId, styleCountMap.getOrDefault(styleId, 0) + 1);
                totalPlayCount++;
            }
        }

        // 计算每个曲风的权重
        Map<Long, Double> styleWeightMap = new HashMap<>();
        for (Map.Entry<Long, Integer> entry : styleCountMap.entrySet()) {
            double weight = (double) entry.getValue() / totalPlayCount;
            styleWeightMap.put(entry.getKey(), weight);
        }

        // 按权重降序排序
        List<Map.Entry<Long, Double>> entryList = new ArrayList<>(styleWeightMap.entrySet());
        entryList.sort((o1, o2) -> o2.getValue().compareTo(o1.getValue()));

        // 转换为有序Map
        Map<Long, Double> orderedStyleWeightMap = new LinkedHashMap<>();
        for (Map.Entry<Long, Double> entry : entryList) {
            orderedStyleWeightMap.put(entry.getKey(), entry.getValue());
        }

        return orderedStyleWeightMap;
    }

    @Override
    public Playlist generatePlaylistByUserId(Long userId, String playlistName, String description) {
        // 获取用户的曲风分类结果
        Map<Long, Double> styleWeightMap = classifyMusicStyleByUserId(userId);
        if (styleWeightMap.isEmpty()) {
            return null;
        }

        // 选择权重最高的前3个曲风
        List<Long> topStyleIds = new ArrayList<>();
        int count = 0;
        for (Long styleId : styleWeightMap.keySet()) {
            topStyleIds.add(styleId);
            count++;
            if (count >= 3) {
                break;
            }
        }

        // 为每个曲风推荐10首歌曲
        List<Song> recommendedSongs = new ArrayList<>();
        for (Long styleId : topStyleIds) {
            List<Song> songs = recommendSongsByStyleId(styleId, 10);
            recommendedSongs.addAll(songs);
        }

        // 去重
        Set<Long> songIdSet = new HashSet<>();
        List<Song> uniqueSongs = new ArrayList<>();
        for (Song song : recommendedSongs) {
            if (!songIdSet.contains(song.getId())) {
                songIdSet.add(song.getId());
                uniqueSongs.add(song);
            }
        }

        // 随机打乱歌曲顺序
        Collections.shuffle(uniqueSongs);

        // 创建歌单
        Playlist playlist = new Playlist();
        playlist.setName(playlistName);
        playlist.setDescription(description);
        playlist.setCreatorId(userId);
        playlist.setType(2); // AI生成
        playlist.setStatus(1); // 启用
        playlist.setPlayCount(0);
        playlist.setCollectCount(0);
        playlist.setSongCount(uniqueSongs.size());
        playlistService.save(playlist);

        // 向歌单添加歌曲
        for (int i = 0; i < uniqueSongs.size(); i++) {
            Song song = uniqueSongs.get(i);
            PlaylistSong playlistSong = new PlaylistSong();
            playlistSong.setPlaylistId(playlist.getId());
            playlistSong.setSongId(song.getId());
            playlistSong.setSortOrder(i + 1);
            playlistSongService.save(playlistSong);
        }

        return playlist;
    }

    @Override
    public List<Song> recommendSongsByStyleId(Long styleId, Integer limit) {
        QueryWrapper<Song> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("style_id", styleId);
        queryWrapper.eq("status", 1);
        queryWrapper.orderByDesc("play_count");
        queryWrapper.last("limit " + limit);
        return songService.list(queryWrapper);
    }

    @Override
    public List<Song> recommendSimilarSongsByUserId(Long userId, Integer limit) {
        // 获取用户最近听的20首歌曲
        List<PlayRecord> playRecords = playRecordService.getByUserId(userId);
        List<Long> recentSongIds = new ArrayList<>();
        int count = 0;
        for (PlayRecord playRecord : playRecords) {
            recentSongIds.add(playRecord.getSongId());
            count++;
            if (count >= 20) {
                break;
            }
        }

        if (recentSongIds.isEmpty()) {
            return new ArrayList<>();
        }

        // 获取这些歌曲的曲风
        List<Song> recentSongs = songService.listByIds(recentSongIds);
        Set<Long> styleIds = new HashSet<>();
        for (Song song : recentSongs) {
            if (song.getStyleId() != null) {
                styleIds.add(song.getStyleId());
            }
        }

        if (styleIds.isEmpty()) {
            return new ArrayList<>();
        }

        // 从这些曲风中推荐歌曲
        QueryWrapper<Song> queryWrapper = new QueryWrapper<>();
        queryWrapper.in("style_id", styleIds);
        queryWrapper.notIn("id", recentSongIds);
        queryWrapper.eq("status", 1);
        queryWrapper.orderByDesc("play_count");
        queryWrapper.last("limit " + limit);
        return songService.list(queryWrapper);
    }

}

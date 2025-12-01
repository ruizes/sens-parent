package com.liuyanzhao.sens.music.service;

import com.liuyanzhao.sens.music.entity.MusicStyle;
import com.liuyanzhao.sens.music.entity.Playlist;
import com.liuyanzhao.sens.music.entity.PlayRecord;
import com.liuyanzhao.sens.music.entity.Song;

import java.util.List;
import java.util.Map;

/**
 * AI音乐推荐Service接口
 * @author 言曌
 * @date 2025/11/28 18:10
 */
public interface AIMusicRecommendService {

    /**
     * 根据用户听歌记录进行AI曲风分类
     * @param userId 用户ID
     * @return 曲风分类结果，key为曲风ID，value为该曲风的权重
     */
    Map<Long, Double> classifyMusicStyleByUserId(Long userId);

    /**
     * 根据用户听歌记录生成AI推荐歌单
     * @param userId 用户ID
     * @param playlistName 歌单名称
     * @param description 歌单描述
     * @return 生成的歌单
     */
    Playlist generatePlaylistByUserId(Long userId, String playlistName, String description);

    /**
     * 根据曲风推荐歌曲
     * @param styleId 曲风ID
     * @param limit 推荐歌曲数量
     * @return 推荐歌曲列表
     */
    List<Song> recommendSongsByStyleId(Long styleId, Integer limit);

    /**
     * 根据用户听歌记录推荐相似歌曲
     * @param userId 用户ID
     * @param limit 推荐歌曲数量
     * @return 推荐歌曲列表
     */
    List<Song> recommendSimilarSongsByUserId(Long userId, Integer limit);

}

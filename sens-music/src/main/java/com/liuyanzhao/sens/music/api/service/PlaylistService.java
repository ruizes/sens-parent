package com.liuyanzhao.sens.music.api.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.liuyanzhao.sens.music.api.entity.Playlist;

import java.util.List;

/**
 * 歌单Service
 * @author 言曌
 * @date 2023-10-05 15:15
 */
public interface PlaylistService extends IService<Playlist> {

    /**
     * 根据用户ID获取歌单
     * @param userId 用户ID
     * @return 歌单列表
     */
    List<Playlist> getByUserId(String userId);

    /**
     * 根据用户ID获取AI生成的歌单
     * @param userId 用户ID
     * @return 歌单列表
     */
    List<Playlist> getAiGeneratedByUserId(String userId);

    /**
     * 为用户生成AI歌单
     * @param userId 用户ID
     * @return 生成的歌单
     */
    Playlist generateAiPlaylist(String userId);

    /**
     * 向歌单中添加歌曲
     * @param playlistId 歌单ID
     * @param songId 歌曲ID
     */
    void addSongToPlaylist(String playlistId, String songId);

    /**
     * 从歌单中移除歌曲
     * @param playlistId 歌单ID
     * @param songId 歌曲ID
     */
    void removeSongFromPlaylist(String playlistId, String songId);

}
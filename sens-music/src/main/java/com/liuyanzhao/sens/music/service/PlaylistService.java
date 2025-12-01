package com.liuyanzhao.sens.music.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.liuyanzhao.sens.music.entity.Playlist;

import java.util.List;

/**
 * 歌单Service接口
 * @author 言曌
 * @date 2025/11/28 17:50
 */
public interface PlaylistService extends IService<Playlist> {

    /**
     * 根据创建者ID获取歌单列表
     * @param creatorId 创建者ID
     * @return 歌单列表
     */
    List<Playlist> getByCreatorId(Long creatorId);

    /**
     * 获取系统推荐的歌单列表
     * @return 歌单列表
     */
    List<Playlist> getRecommendPlaylists();

    /**
     * 获取AI生成的歌单列表
     * @param userId 用户ID
     * @return 歌单列表
     */
    List<Playlist> getAIGeneratedPlaylists(Long userId);

}

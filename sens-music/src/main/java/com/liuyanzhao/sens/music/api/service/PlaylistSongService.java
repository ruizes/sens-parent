package com.liuyanzhao.sens.music.api.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.liuyanzhao.sens.music.api.entity.PlaylistSong;

import java.util.List;

/**
 * 歌单歌曲关联Service
 * @author 言曌
 * @date 2023-10-05 15:15
 */
public interface PlaylistSongService extends IService<PlaylistSong> {

    /**
     * 根据歌单ID获取歌曲列表
     * @param playlistId 歌单ID
     * @return 歌曲列表
     */
    List<PlaylistSong> getByPlaylistId(Long playlistId);

    /**
     * 根据歌曲ID获取歌单列表
     * @param songId 歌曲ID
     * @return 歌单列表
     */
    List<PlaylistSong> getBySongId(Long songId);

}
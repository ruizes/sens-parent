package com.liuyanzhao.sens.music.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.liuyanzhao.sens.music.entity.PlaylistSong;

import java.util.List;

/**
 * 歌单歌曲关联Service接口
 * @author 言曌
 * @date 2025/11/28 18:00
 */
public interface PlaylistSongService extends IService<PlaylistSong> {

    /**
     * 根据歌单ID获取歌曲列表
     * @param playlistId 歌单ID
     * @return 歌单歌曲关联列表
     */
    List<PlaylistSong> getByPlaylistId(Long playlistId);

    /**
     * 根据歌曲ID获取歌单列表
     * @param songId 歌曲ID
     * @return 歌单歌曲关联列表
     */
    List<PlaylistSong> getBySongId(Long songId);

    /**
     * 向歌单添加歌曲
     * @param playlistId 歌单ID
     * @param songId 歌曲ID
     * @return 是否添加成功
     */
    boolean addSongToPlaylist(Long playlistId, Long songId);

    /**
     * 从歌单移除歌曲
     * @param playlistId 歌单ID
     * @param songId 歌曲ID
     * @return 是否移除成功
     */
    boolean removeSongFromPlaylist(Long playlistId, Long songId);

}

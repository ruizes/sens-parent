package com.liuyanzhao.sens.music.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.liuyanzhao.sens.common.base.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 歌单歌曲关联实体类
 * @author 言曌
 * @date 2025/11/28 16:50
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("music_playlist_song")
public class PlaylistSong extends BaseEntity {

    /**
     * 歌单ID
     */
    private Long playlistId;

    /**
     * 歌曲ID
     */
    private Long songId;

    /**
     * 排序字段
     */
    private Integer sortOrder;

}

package com.liuyanzhao.sens.music.api.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.liuyanzhao.sens.common.base.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;
import java.util.Date;

/**
 * 歌单歌曲关联实体类
 * @author 言曌
 * @date 2023-10-05 15:15
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("playlist_song")
public class PlaylistSong extends BaseEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 歌单ID
     */
    private String playlistId;

    /**
     * 歌曲ID
     */
    private String songId;

    /**
     * 排序
     */
    private Integer sort;

}
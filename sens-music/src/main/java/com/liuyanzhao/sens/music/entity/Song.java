package com.liuyanzhao.sens.music.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.liuyanzhao.sens.common.base.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 歌曲实体类
 * @author 言曌
 * @date 2025/11/28 16:30
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("music_song")
public class Song extends BaseEntity {

    /**
     * 歌曲名称
     */
    private String name;

    /**
     * 歌手名称
     */
    private String singer;

    /**
     * 专辑名称
     */
    private String album;

    /**
     * 歌曲时长（秒）
     */
    private Integer duration;

    /**
     * 歌曲链接
     */
    private String url;

    /**
     * 歌曲封面链接
     */
    private String coverUrl;

    /**
     * 曲风ID
     */
    private Long styleId;

    /**
     * 歌词
     */
    private String lyrics;

    /**
     * 播放次数
     */
    private Integer playCount;

    /**
     * 喜欢次数
     */
    private Integer likeCount;

    /**
     * 评论次数
     */
    private Integer commentCount;

    /**
     * 状态：0-禁用，1-启用
     */
    private Integer status;

}

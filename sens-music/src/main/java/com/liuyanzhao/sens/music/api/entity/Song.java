package com.liuyanzhao.sens.music.api.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.liuyanzhao.sens.common.base.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;
import java.util.Date;

/**
 * 歌曲实体类
 * @author 言曌
 * @date 2023-10-05 15:15
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("song")
public class Song extends BaseEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 歌曲名称
     */
    private String name;

    /**
     * 歌手
     */
    private String artist;

    /**
     * 专辑
     */
    private String album;

    /**
     * 曲风ID
     */
    private String genreId;

    /**
     * 时长（秒）
     */
    private Integer duration;

    /**
     * 播放链接
     */
    private String url;

    /**
     * 封面链接
     */
    private String coverUrl;

    /**
     * 歌词
     */
    private String lyrics;

    /**
     * 发行时间
     */
    private Date releaseDate;

    /**
     * 播放次数
     */
    private Integer playCount;

    /**
     * 收藏次数
     */
    private Integer favoriteCount;

    /**
     * 评论次数
     */
    private Integer commentCount;

}
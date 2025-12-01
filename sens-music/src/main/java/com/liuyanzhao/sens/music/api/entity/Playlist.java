package com.liuyanzhao.sens.music.api.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.liuyanzhao.sens.common.base.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;
import java.util.Date;

/**
 * 歌单实体类
 * @author 言曌
 * @date 2023-10-05 15:15
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("playlist")
public class Playlist extends BaseEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 歌单名称
     */
    private String name;

    /**
     * 歌单描述
     */
    private String description;

    /**
     * 封面链接
     */
    private String coverUrl;

    /**
     * 用户ID
     */
    private String userId;

    /**
     * 歌曲数量
     */
    private Integer songCount;

    /**
     * 是否公开
     */
    private Boolean isPublic;

    /**
     * 是否是AI生成的
     */
    private Boolean isAiGenerated;

}
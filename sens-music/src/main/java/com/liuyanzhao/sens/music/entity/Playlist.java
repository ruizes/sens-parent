package com.liuyanzhao.sens.music.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.liuyanzhao.sens.common.base.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 歌单实体类
 * @author 言曌
 * @date 2025/11/28 16:45
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("music_playlist")
public class Playlist extends BaseEntity {

    /**
     * 歌单名称
     */
    private String name;

    /**
     * 歌单描述
     */
    private String description;

    /**
     * 歌单封面链接
     */
    private String coverUrl;

    /**
     * 创建者ID
     */
    private Long creatorId;

    /**
     * 歌单类型：0-自定义，1-系统推荐，2-AI生成
     */
    private Integer type;

    /**
     * 状态：0-禁用，1-启用，2-私有
     */
    private Integer status;

    /**
     * 播放次数
     */
    private Integer playCount;

    /**
     * 收藏次数
     */
    private Integer collectCount;

    /**
     * 歌曲数量
     */
    private Integer songCount;

}

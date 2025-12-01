package com.liuyanzhao.sens.music.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.liuyanzhao.sens.common.base.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 曲风实体类
 * @author 言曌
 * @date 2025/11/28 16:40
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("music_style")
public class MusicStyle extends BaseEntity {

    /**
     * 曲风名称
     */
    private String name;

    /**
     * 曲风描述
     */
    private String description;

    /**
     * 曲风图标链接
     */
    private String iconUrl;

    /**
     * 状态：0-禁用，1-启用
     */
    private Integer status;

    /**
     * 排序字段
     */
    private Integer sortOrder;

}

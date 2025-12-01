package com.liuyanzhao.sens.music.api.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.liuyanzhao.sens.common.base.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;
import java.util.Date;

/**
 * 曲风实体类
 * @author 言曌
 * @date 2023-10-05 15:15
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("genre")
public class Genre extends BaseEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 曲风名称
     */
    private String name;

    /**
     * 曲风描述
     */
    private String description;

}
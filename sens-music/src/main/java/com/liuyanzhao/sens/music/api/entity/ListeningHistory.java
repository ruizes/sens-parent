package com.liuyanzhao.sens.music.api.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.liuyanzhao.sens.common.base.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;
import java.util.Date;

/**
 * 听歌记录实体类
 * @author 言曌
 * @date 2023-10-05 15:15
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("listening_history")
public class ListeningHistory extends BaseEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 用户ID
     */
    private String userId;

    /**
     * 歌曲ID
     */
    private String songId;

    /**
     * 播放时间
     */
    private Date playTime;

    /**
     * 播放时长（秒）
     */
    private Integer playDuration;

}
package com.liuyanzhao.sens.music.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.liuyanzhao.sens.common.base.BaseEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 听歌记录实体类
 * @author 言曌
 * @date 2025/11/28 16:35
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("music_play_record")
public class PlayRecord extends BaseEntity {

    /**
     * 用户ID
     */
    private Long userId;

    /**
     * 歌曲ID
     */
    private Long songId;

    /**
     * 播放时长（秒）
     */
    private Integer playDuration;

    /**
     * 播放时间（精确到秒）
     */
    private String playTime;

    /**
     * 设备类型：0-未知，1-手机，2-电脑，3-平板
     */
    private Integer deviceType;

}

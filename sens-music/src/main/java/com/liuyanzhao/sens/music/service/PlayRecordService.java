package com.liuyanzhao.sens.music.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.liuyanzhao.sens.music.entity.PlayRecord;

import java.util.List;

/**
 * 听歌记录Service接口
 * @author 言曌
 * @date 2025/11/28 17:30
 */
public interface PlayRecordService extends IService<PlayRecord> {

    /**
     * 根据用户ID获取听歌记录
     * @param userId 用户ID
     * @return 听歌记录列表
     */
    List<PlayRecord> getByUserId(Long userId);

    /**
     * 根据用户ID和时间范围获取听歌记录
     * @param userId 用户ID
     * @param startTime 开始时间
     * @param endTime 结束时间
     * @return 听歌记录列表
     */
    List<PlayRecord> getByUserIdAndTimeRange(Long userId, String startTime, String endTime);

}

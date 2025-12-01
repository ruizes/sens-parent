package com.liuyanzhao.sens.music.api.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.liuyanzhao.sens.music.api.entity.ListeningHistory;

import java.util.List;

/**
 * 听歌记录Service
 * @author 言曌
 * @date 2023-10-05 15:15
 */
public interface ListeningHistoryService extends IService<ListeningHistory> {

    /**
     * 根据用户ID获取听歌记录
     * @param userId 用户ID
     * @return 听歌记录列表
     */
    List<ListeningHistory> getByUserId(String userId);

    /**
     * 根据用户ID和时间范围获取听歌记录
     * @param userId 用户ID
     * @param startDate 开始时间
     * @param endDate 结束时间
     * @return 听歌记录列表
     */
    List<ListeningHistory> getByUserIdAndDateRange(String userId, String startDate, String endDate);

    /**
     * 记录用户听歌历史
     * @param userId 用户ID
     * @param songId 歌曲ID
     * @param playDuration 播放时长（秒）
     */
    void recordListeningHistory(String userId, String songId, Integer playDuration);

}
package com.liuyanzhao.sens.music.web.controller;

import com.liuyanzhao.sens.common.vo.Response;
import com.liuyanzhao.sens.music.api.entity.ListeningHistory;
import com.liuyanzhao.sens.music.api.service.ListeningHistoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 听歌记录Controller
 * @author 言曌
 * @date 2023-10-05 15:15
 */
@RestController
@RequestMapping("/listening-history")
public class ListeningHistoryController {

    @Autowired
    private ListeningHistoryService listeningHistoryService;

    /**
     * 根据用户ID获取听歌记录
     * @param userId 用户ID
     * @return 听歌记录列表
     */
    @GetMapping("/get-by-user/{userId}")
    public Response<List<ListeningHistory>> getByUserId(@PathVariable String userId) {
        List<ListeningHistory> listeningHistoryList = listeningHistoryService.getByUserId(userId);
        return Response.yes(listeningHistoryList);
    }

    /**
     * 根据用户ID和时间范围获取听歌记录
     * @param userId 用户ID
     * @param startDate 开始时间
     * @param endDate 结束时间
     * @return 听歌记录列表
     */
    @GetMapping("/get-by-user-and-date-range")
    public Response<List<ListeningHistory>> getByUserIdAndDateRange(@RequestParam String userId, @RequestParam String startDate, @RequestParam String endDate) {
        List<ListeningHistory> listeningHistoryList = listeningHistoryService.getByUserIdAndDateRange(userId, startDate, endDate);
        return Response.yes(listeningHistoryList);
    }

    /**
     * 记录用户听歌历史
     * @param userId 用户ID
     * @param songId 歌曲ID
     * @param playDuration 播放时长（秒）
     * @return 操作结果
     */
    @PostMapping("/record")
    public Response<String> record(@RequestParam Long userId, @RequestParam Long songId, @RequestParam Integer playDuration) {
        listeningHistoryService.recordListeningHistory(userId, songId, playDuration);
        return Response.success("记录成功");
    }

}
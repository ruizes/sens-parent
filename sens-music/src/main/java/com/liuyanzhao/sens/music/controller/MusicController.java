package com.liuyanzhao.sens.music.controller;

import com.liuyanzhao.sens.music.service.MusicService;
import com.liuyanzhao.sens.common.vo.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

/**
 * 音乐控制器
 * @author 言曌
 * @date 2023-05-03
 */
@RestController
@RequestMapping("/api/music")
public class MusicController {

    @Autowired
    private MusicService musicService;

    /**
     * 评论音乐
     * @param params 请求参数
     * @return 结果
     */
    @PostMapping("/comment")
    public Response<Map<String, Object>> commentMusic(@RequestBody Map<String, String> params) {
        String userId = params.get("userId");
        String musicId = params.get("musicId");
        String musicName = params.get("musicName");
        String comment = params.get("comment");
        
        if (userId == null || userId.isEmpty()) {
            return Response.no("用户ID不能为空");
        }
        
        if (musicId == null || musicId.isEmpty()) {
            return Response.no("音乐ID不能为空");
        }
        
        if (musicName == null || musicName.isEmpty()) {
            return Response.no("音乐名称不能为空");
        }
        
        if (comment == null || comment.isEmpty()) {
            return Response.no("评论内容不能为空");
        }
        
        boolean success = musicService.commentMusic(userId, musicId, musicName, comment);
        
        Map<String, Object> result = new HashMap<>();
        result.put("success", success);
        
        if (success) {
            result.put("message", "评论音乐成功，已自动获得积分");
        } else {
            result.put("message", "评论音乐失败");
        }
        
        return Response.yes(result);
    }
}

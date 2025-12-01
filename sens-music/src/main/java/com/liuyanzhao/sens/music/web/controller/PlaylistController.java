package com.liuyanzhao.sens.music.web.controller;

import com.liuyanzhao.sens.common.vo.Response;
import com.liuyanzhao.sens.music.api.entity.Playlist;
import com.liuyanzhao.sens.music.api.service.PlaylistService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 歌单Controller
 * @author 言曌
 * @date 2023-10-05 15:15
 */
@RestController
@RequestMapping("/playlist")
public class PlaylistController {

    @Autowired
    private PlaylistService playlistService;

    /**
     * 根据用户ID获取歌单
     * @param userId 用户ID
     * @return 歌单列表
     */
    @GetMapping("/get-by-user/{userId}")
    public Response<List<Playlist>> getByUserId(@PathVariable Long userId) {
        List<Playlist> playlistList = playlistService.getByUserId(userId);
        return Response.success(playlistList);
    }

    /**
     * 根据用户ID获取AI生成的歌单
     * @param userId 用户ID
     * @return 歌单列表
     */
    @GetMapping("/get-ai-generated-by-user/{userId}")
    public Response<List<Playlist>> getAiGeneratedByUserId(@PathVariable Long userId) {
        List<Playlist> playlistList = playlistService.getAiGeneratedByUserId(userId);
        return Response.success(playlistList);
    }

    /**
     * 为用户生成AI歌单
     * @param userId 用户ID
     * @return 生成的歌单
     */
    @PostMapping("/generate-ai/{userId}")
    public Response<Playlist> generateAiPlaylist(@PathVariable Long userId) {
        Playlist playlist = playlistService.generateAiPlaylist(userId);
        return Response.success(playlist);
    }

    /**
     * 向歌单中添加歌曲
     * @param playlistId 歌单ID
     * @param songId 歌曲ID
     * @return 操作结果
     */
    @PostMapping("/add-song")
    public Response<String> addSongToPlaylist(@RequestParam Long playlistId, @RequestParam Long songId) {
        playlistService.addSongToPlaylist(playlistId, songId);
        return Response.success("添加成功");
    }

    /**
     * 从歌单中移除歌曲
     * @param playlistId 歌单ID
     * @param songId 歌曲ID
     * @return 操作结果
     */
    @PostMapping("/remove-song")
    public Response<String> removeSongFromPlaylist(@RequestParam Long playlistId, @RequestParam Long songId) {
        playlistService.removeSongFromPlaylist(playlistId, songId);
        return Response.success("移除成功");
    }

    /**
     * 添加歌单
     * @param playlist 歌单信息
     * @return 操作结果
     */
    @PostMapping("/add")
    public Response<String> add(@RequestBody Playlist playlist) {
        boolean result = playlistService.save(playlist);
        if (result) {
            return Response.success("添加成功");
        } else {
            return Response.fail("添加失败");
        }
    }

    /**
     * 更新歌单
     * @param playlist 歌单信息
     * @return 操作结果
     */
    @PutMapping("/update")
    public Response<String> update(@RequestBody Playlist playlist) {
        boolean result = playlistService.updateById(playlist);
        if (result) {
            return Response.success("更新成功");
        } else {
            return Response.fail("更新失败");
        }
    }

    /**
     * 删除歌单
     * @param id 歌单ID
     * @return 操作结果
     */
    @DeleteMapping("/delete/{id}")
    public Response<String> delete(@PathVariable Long id) {
        boolean result = playlistService.removeById(id);
        if (result) {
            return Response.success("删除成功");
        } else {
            return Response.fail("删除失败");
        }
    }

}
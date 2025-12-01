package com.liuyanzhao.sens.music.controller;

import com.liuyanzhao.sens.common.vo.Response;
import com.liuyanzhao.sens.music.entity.MusicStyle;
import com.liuyanzhao.sens.music.entity.Playlist;
import com.liuyanzhao.sens.music.entity.PlayRecord;
import com.liuyanzhao.sens.music.entity.Song;
import com.liuyanzhao.sens.music.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * 音乐服务控制器
 * @author 言曌
 * @date 2025/11/28 18:20
 */
@RestController
@RequestMapping("/music")
public class MusicController {

    @Autowired
    private SongService songService;

    @Autowired
    private PlayRecordService playRecordService;

    @Autowired
    private MusicStyleService musicStyleService;

    @Autowired
    private PlaylistService playlistService;

    @Autowired
    private AIMusicRecommendService aiMusicRecommendService;

    /**
     * 获取歌曲列表
     * @param page 页码
     * @param size 每页数量
     * @return 歌曲列表
     */
    @GetMapping("/songs")
    public Response<List<Song>> getSongList(@RequestParam(defaultValue = "1") Integer page, 
                                                @RequestParam(defaultValue = "10") Integer size) {
        // TODO: 实现分页查询歌曲列表
        List<Song> songs = songService.list();
        return Response.success(songs);
    }

    /**
     * 获取歌曲详情
     * @param id 歌曲ID
     * @return 歌曲详情
     */
    @GetMapping("/songs/{id}")
    public Response<Song> getSongById(@PathVariable Long id) {
        Song song = songService.getById(id);
        if (song == null) {
            return Response.failure("歌曲不存在");
        }
        return Response.success(song);
    }

    /**
     * 添加听歌记录
     * @param playRecord 听歌记录
     * @return 操作结果
     */
    @PostMapping("/play-records")
    public Response<Void> addPlayRecord(@RequestBody PlayRecord playRecord) {
        boolean success = playRecordService.save(playRecord);
        if (success) {
            return Response.success();
        } else {
            return Response.failure("添加听歌记录失败");
        }
    }

    /**
     * 获取用户听歌记录
     * @param userId 用户ID
     * @return 听歌记录列表
     */
    @GetMapping("/play-records/{userId}")
    public Response<List<PlayRecord>> getPlayRecordByUserId(@PathVariable Long userId) {
        List<PlayRecord> playRecords = playRecordService.getByUserId(userId);
        return Response.success(playRecords);
    }

    /**
     * 获取曲风列表
     * @return 曲风列表
     */
    @GetMapping("/styles")
    public Response<List<MusicStyle>> getMusicStyleList() {
        List<MusicStyle> styles = musicStyleService.getEnabledStyles();
        return Response.success(styles);
    }

    /**
     * 获取歌单列表
     * @param page 页码
     * @param size 每页数量
     * @return 歌单列表
     */
    @GetMapping("/playlists")
    public Response<List<Playlist>> getPlaylistList(@RequestParam(defaultValue = "1") Integer page, 
                                                        @RequestParam(defaultValue = "10") Integer size) {
        // TODO: 实现分页查询歌单列表
        List<Playlist> playlists = playlistService.list();
        return Response.success(playlists);
    }

    /**
     * 获取歌单详情
     * @param id 歌单ID
     * @return 歌单详情
     */
    @GetMapping("/playlists/{id}")
    public Response<Playlist> getPlaylistById(@PathVariable Long id) {
        Playlist playlist = playlistService.getById(id);
        if (playlist == null) {
            return Response.failure("歌单不存在");
        }
        return Response.success(playlist);
    }

    /**
     * AI曲风分类
     * @param userId 用户ID
     * @return 曲风分类结果
     */
    @GetMapping("/ai/classify-style/{userId}")
    public Response<Map<Long, Double>> classifyMusicStyleByUserId(@PathVariable Long userId) {
        Map<Long, Double> styleWeightMap = aiMusicRecommendService.classifyMusicStyleByUserId(userId);
        return Response.success(styleWeightMap);
    }

    /**
     * 生成AI推荐歌单
     * @param userId 用户ID
     * @param playlistName 歌单名称
     * @param description 歌单描述
     * @return 生成的歌单
     */
    @PostMapping("/ai/generate-playlist/{userId}")
    public Response<Playlist> generatePlaylistByUserId(@PathVariable Long userId, 
                                                           @RequestParam String playlistName, 
                                                           @RequestParam(required = false) String description) {
        Playlist playlist = aiMusicRecommendService.generatePlaylistByUserId(userId, playlistName, description);
        if (playlist == null) {
            return Response.failure("生成歌单失败");
        }
        return Response.success(playlist);
    }

    /**
     * 根据曲风推荐歌曲
     * @param styleId 曲风ID
     * @param limit 推荐歌曲数量
     * @return 推荐歌曲列表
     */
    @GetMapping("/ai/recommend-by-style/{styleId}")
    public Response<List<Song>> recommendSongsByStyleId(@PathVariable Long styleId, 
                                                             @RequestParam(defaultValue = "10") Integer limit) {
        List<Song> songs = aiMusicRecommendService.recommendSongsByStyleId(styleId, limit);
        return Response.success(songs);
    }

    /**
     * 根据用户听歌记录推荐相似歌曲
     * @param userId 用户ID
     * @param limit 推荐歌曲数量
     * @return 推荐歌曲列表
     */
    @GetMapping("/ai/recommend-similar/{userId}")
    public Response<List<Song>> recommendSimilarSongsByUserId(@PathVariable Long userId, 
                                                                   @RequestParam(defaultValue = "10") Integer limit) {
        List<Song> songs = aiMusicRecommendService.recommendSimilarSongsByUserId(userId, limit);
        return Response.success(songs);
    }

}

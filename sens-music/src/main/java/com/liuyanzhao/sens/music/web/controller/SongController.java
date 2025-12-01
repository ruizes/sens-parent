package com.liuyanzhao.sens.music.web.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.liuyanzhao.sens.common.vo.Response;
import com.liuyanzhao.sens.music.api.entity.Song;
import com.liuyanzhao.sens.music.api.service.SongService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 歌曲Controller
 * @author 言曌
 * @date 2023-10-05 15:15
 */
@RestController
@RequestMapping("/song")
public class SongController {

    @Autowired
    private SongService songService;

    /**
     * 获取所有歌曲
     * @return 歌曲列表
     */
    @GetMapping("/list")
    public Response<List<Song>> list() {
        List<Song> songList = songService.list();
        return Response.success(songList);
    }

    /**
     * 分页获取歌曲
     * @param page 页码
     * @param size 每页大小
     * @return 分页歌曲列表
     */
    @GetMapping("/page")
    public Response<IPage<Song>> page(@RequestParam Integer page, @RequestParam Integer size) {
        Page<Song> songPage = new Page<>(page, size);
        IPage<Song> songIPage = songService.page(songPage);
        return Response.success(songIPage);
    }

    /**
     * 根据ID获取歌曲
     * @param id 歌曲ID
     * @return 歌曲信息
     */
    @GetMapping("/get/{id}")
    public Response<Song> getById(@PathVariable Long id) {
        Song song = songService.getById(id);
        return Response.yes(song);
    }

    /**
     * 添加歌曲
     * @param song 歌曲信息
     * @return 操作结果
     */
    @PostMapping("/add")
    public Response<String> add(@RequestBody Song song) {
        boolean result = songService.save(song);
        if (result) {
            return Response.yes("添加成功");
        } else {
            return Response.no("添加失败");
        }
    }

    /**
     * 更新歌曲
     * @param song 歌曲信息
     * @return 操作结果
     */
    @PutMapping("/update")
    public Response<String> update(@RequestBody Song song) {
        boolean result = songService.updateById(song);
        if (result) {
            return Response.yes("更新成功");
        } else {
            return Response.no("更新失败");
        }
    }

    /**
     * 删除歌曲
     * @param id 歌曲ID
     * @return 操作结果
     */
    @DeleteMapping("/delete/{id}")
    public Response<String> delete(@PathVariable Long id) {
        boolean result = songService.removeById(id);
        if (result) {
            return Response.yes("删除成功");
        } else {
            return Response.no("删除失败");
        }
    }

}
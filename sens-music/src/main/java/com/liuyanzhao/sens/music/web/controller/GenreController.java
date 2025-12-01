package com.liuyanzhao.sens.music.web.controller;

import com.liuyanzhao.sens.common.vo.Response;
import com.liuyanzhao.sens.music.api.entity.Genre;
import com.liuyanzhao.sens.music.api.service.GenreService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 曲风Controller
 * @author 言曌
 * @date 2023-10-05 15:15
 */
@RestController
@RequestMapping("/genre")
public class GenreController {

    @Autowired
    private GenreService genreService;

    /**
     * 获取所有曲风
     * @return 曲风列表
     */
    @GetMapping("/list")
    public Response<List<Genre>> list() {
        List<Genre> genreList = genreService.list();
        return Response.yes(genreList);
    }

    /**
     * 根据ID获取曲风
     * @param id 曲风ID
     * @return 曲风信息
     */
    @GetMapping("/get/{id}")
    public Response<Genre> getById(@PathVariable Long id) {
        Genre genre = genreService.getById(id);
        return Response.yes(genre);
    }

    /**
     * 添加曲风
     * @param genre 曲风信息
     * @return 操作结果
     */
    @PostMapping("/add")
    public Response<String> add(@RequestBody Genre genre) {
        boolean result = genreService.save(genre);
        if (result) {
            return Response.yes("添加成功");
        } else {
            return Response.no("添加失败");
        }
    }

    /**
     * 更新曲风
     * @param genre 曲风信息
     * @return 操作结果
     */
    @PutMapping("/update")
    public Response<String> update(@RequestBody Genre genre) {
        boolean result = genreService.updateById(genre);
        if (result) {
            return Response.yes("更新成功");
        } else {
            return Response.no("更新失败");
        }
    }

    /**
     * 删除曲风
     * @param id 曲风ID
     * @return 操作结果
     */
    @DeleteMapping("/delete/{id}")
    public Response<String> delete(@PathVariable Long id) {
        boolean result = genreService.removeById(id);
        if (result) {
            return Response.yes("删除成功");
        } else {
            return Response.no("删除失败");
        }
    }

}
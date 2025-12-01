package com.liuyanzhao.sens.music.core.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.liuyanzhao.sens.music.api.entity.Genre;
import org.apache.ibatis.annotations.Mapper;

/**
 * 曲风Mapper
 * @author 言曌
 * @date 2023-10-05 15:15
 */
@Mapper
public interface GenreMapper extends BaseMapper<Genre> {

}
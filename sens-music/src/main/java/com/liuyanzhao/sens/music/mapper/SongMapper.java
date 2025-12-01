package com.liuyanzhao.sens.music.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.liuyanzhao.sens.music.entity.Song;
import org.apache.ibatis.annotations.Mapper;

/**
 * 歌曲Mapper接口
 * @author 言曌
 * @date 2025/11/28 16:55
 */
@Mapper
public interface SongMapper extends BaseMapper<Song> {

}

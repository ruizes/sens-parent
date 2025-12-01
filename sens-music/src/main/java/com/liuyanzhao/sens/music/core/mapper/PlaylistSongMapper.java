package com.liuyanzhao.sens.music.core.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.liuyanzhao.sens.music.api.entity.PlaylistSong;
import org.apache.ibatis.annotations.Mapper;

/**
 * 歌单歌曲关联Mapper
 * @author 言曌
 * @date 2023-10-05 15:15
 */
@Mapper
public interface PlaylistSongMapper extends BaseMapper<PlaylistSong> {

}
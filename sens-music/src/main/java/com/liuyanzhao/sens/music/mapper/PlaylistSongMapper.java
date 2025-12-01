package com.liuyanzhao.sens.music.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.liuyanzhao.sens.music.entity.PlaylistSong;
import org.apache.ibatis.annotations.Mapper;

/**
 * 歌单歌曲关联Mapper接口
 * @author 言曌
 * @date 2025/11/28 17:15
 */
@Mapper
public interface PlaylistSongMapper extends BaseMapper<PlaylistSong> {

}

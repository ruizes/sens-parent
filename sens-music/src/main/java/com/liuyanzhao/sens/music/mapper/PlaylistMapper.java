package com.liuyanzhao.sens.music.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.liuyanzhao.sens.music.entity.Playlist;
import org.apache.ibatis.annotations.Mapper;

/**
 * 歌单Mapper接口
 * @author 言曌
 * @date 2025/11/28 17:10
 */
@Mapper
public interface PlaylistMapper extends BaseMapper<Playlist> {

}

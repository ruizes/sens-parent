package com.liuyanzhao.sens.music.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.liuyanzhao.sens.music.entity.Song;
import com.liuyanzhao.sens.music.mapper.SongMapper;
import com.liuyanzhao.sens.music.service.SongService;
import org.springframework.stereotype.Service;

/**
 * 歌曲Service实现类
 * @author 言曌
 * @date 2025/11/28 17:25
 */
@Service
public class SongServiceImpl extends ServiceImpl<SongMapper, Song> implements SongService {

}

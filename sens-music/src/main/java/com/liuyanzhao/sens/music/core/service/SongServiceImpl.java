package com.liuyanzhao.sens.music.core.service;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.liuyanzhao.sens.music.api.entity.Song;
import com.liuyanzhao.sens.music.api.service.SongService;
import com.liuyanzhao.sens.music.core.mapper.SongMapper;
import org.springframework.stereotype.Service;

/**
 * 歌曲Service实现类
 * @author 言曌
 * @date 2023-10-05 15:15
 */
@Service
public class SongServiceImpl extends ServiceImpl<SongMapper, Song> implements SongService {

}
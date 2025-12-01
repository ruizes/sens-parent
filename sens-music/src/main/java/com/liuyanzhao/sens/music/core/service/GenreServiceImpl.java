package com.liuyanzhao.sens.music.core.service;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.liuyanzhao.sens.music.api.entity.Genre;
import com.liuyanzhao.sens.music.api.service.GenreService;
import com.liuyanzhao.sens.music.core.mapper.GenreMapper;
import org.springframework.stereotype.Service;

/**
 * 曲风Service实现类
 * @author 言曌
 * @date 2023-10-05 15:15
 */
@Service
public class GenreServiceImpl extends ServiceImpl<GenreMapper, Genre> implements GenreService {

}
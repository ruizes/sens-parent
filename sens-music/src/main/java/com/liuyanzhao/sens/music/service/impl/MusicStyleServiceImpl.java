package com.liuyanzhao.sens.music.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.liuyanzhao.sens.music.entity.MusicStyle;
import com.liuyanzhao.sens.music.mapper.MusicStyleMapper;
import com.liuyanzhao.sens.music.service.MusicStyleService;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 曲风Service实现类
 * @author 言曌
 * @date 2025/11/28 17:45
 */
@Service
public class MusicStyleServiceImpl extends ServiceImpl<MusicStyleMapper, MusicStyle> implements MusicStyleService {

    @Override
    public List<MusicStyle> getEnabledStyles() {
        QueryWrapper<MusicStyle> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("status", 1);
        queryWrapper.orderByAsc("sort_order");
        return list(queryWrapper);
    }

}

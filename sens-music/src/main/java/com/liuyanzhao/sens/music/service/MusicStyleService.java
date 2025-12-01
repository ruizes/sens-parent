package com.liuyanzhao.sens.music.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.liuyanzhao.sens.music.entity.MusicStyle;

import java.util.List;

/**
 * 曲风Service接口
 * @author 言曌
 * @date 2025/11/28 17:40
 */
public interface MusicStyleService extends IService<MusicStyle> {

    /**
     * 获取启用的曲风列表
     * @return 曲风列表
     */
    List<MusicStyle> getEnabledStyles();

}

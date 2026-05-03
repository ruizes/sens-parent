package com.liuyanzhao.sens.music.service;

/**
 * 音乐服务接口
 * @author 言曌
 * @date 2023-05-03
 */
public interface MusicService {

    /**
     * 评论音乐
     * @param userId 用户ID
     * @param musicId 音乐ID
     * @param musicName 音乐名称
     * @param comment 评论内容
     * @return 是否成功
     */
    boolean commentMusic(String userId, String musicId, String musicName, String comment);
}

package com.liuyanzhao.sens.music.service.impl;

import com.liuyanzhao.sens.music.client.PointServiceClient;
import com.liuyanzhao.sens.music.service.MusicService;
import com.liuyanzhao.sens.common.util.SnowFlakeUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 音乐服务实现类
 * @author 言曌
 * @date 2023-05-03
 */
@Service
public class MusicServiceImpl implements MusicService {

    private static final Logger logger = LoggerFactory.getLogger(MusicServiceImpl.class);

    @Autowired
    private PointServiceClient pointServiceClient;

    @Override
    public boolean commentMusic(String userId, String musicId, String musicName, String comment) {
        try {
            // 1. 生成评论ID
            String commentId = "comment" + SnowFlakeUtil.getFlowIdInstance().nextId();
            
            logger.info("用户 {} 评论音乐: musicId={}, musicName={}, commentId={}", userId, musicId, musicName, commentId);
            
            // 2. 这里可以添加保存评论到数据库的逻辑
            // 为了简化演示，我们跳过实际的数据库保存
            
            // 3. 调用积分服务，为用户增加积分
            boolean pointsSuccess = pointServiceClient.earnPointsFromMusicComment(userId, musicId, musicName);
            
            if (pointsSuccess) {
                logger.info("用户 {} 评论音乐获得积分成功", userId);
            } else {
                logger.warn("用户 {} 评论音乐获得积分失败", userId);
            }
            
            return true;
        } catch (Exception e) {
            logger.error("评论音乐失败", e);
            return false;
        }
    }
}

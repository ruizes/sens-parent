package com.liuyanzhao.sens.blog.service.impl;

import com.liuyanzhao.sens.blog.client.PointServiceClient;
import com.liuyanzhao.sens.blog.service.BlogService;
import com.liuyanzhao.sens.common.util.SnowFlakeUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 博客服务实现类
 * @author 言曌
 * @date 2023-05-03
 */
@Service
public class BlogServiceImpl implements BlogService {

    private static final Logger logger = LoggerFactory.getLogger(BlogServiceImpl.class);

    @Autowired
    private PointServiceClient pointServiceClient;

    @Override
    public boolean publishBlog(String userId, String title, String content) {
        try {
            // 1. 生成博客ID
            String blogId = "blog" + SnowFlakeUtil.getFlowIdInstance().nextId();
            
            logger.info("用户 {} 发表博客: blogId={}, title={}", userId, blogId, title);
            
            // 2. 这里可以添加保存博客到数据库的逻辑
            // 为了简化演示，我们跳过实际的数据库保存
            
            // 3. 调用积分服务，为用户增加积分
            boolean pointsSuccess = pointServiceClient.earnPointsFromBlog(userId, blogId, title);
            
            if (pointsSuccess) {
                logger.info("用户 {} 发表博客获得积分成功", userId);
            } else {
                logger.warn("用户 {} 发表博客获得积分失败", userId);
            }
            
            return true;
        } catch (Exception e) {
            logger.error("发表博客失败", e);
            return false;
        }
    }
}

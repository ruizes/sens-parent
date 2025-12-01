package com.liuyanzhao.sens.music.config;

import com.baomidou.mybatisplus.extension.plugins.PaginationInterceptor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * MyBatis Plus配置类
 * @author 言曌
 * @date 2025/11/28 18:30
 */
@Configuration
public class MybatisPlusConfig {

    /**
     * 分页插件
     * @return 分页插件实例
     */
    @Bean
    public PaginationInterceptor paginationInterceptor() {
        return new PaginationInterceptor();
    }

}

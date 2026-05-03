package com.liuyanzhao.sens.virtualasset;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
@MapperScan("com.liuyanzhao.sens.virtualasset.mapper")
public class SensVirtualAssetApplication {

    public static void main(String[] args) {
        SpringApplication.run(SensVirtualAssetApplication.class, args);
    }

}
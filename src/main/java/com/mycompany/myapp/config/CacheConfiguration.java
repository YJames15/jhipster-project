package com.mycompany.myapp.config;

import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.context.annotation.Configuration;
import tech.jhipster.config.JHipsterProperties;

@Configuration
@EnableCaching
@EnableConfigurationProperties(JHipsterProperties.class)
public class CacheConfiguration {
    // 适配 Spring Boot 4.0 + JHipster 9.0 修复编译错误
    // 移除了不兼容的 CacheManagerCustomizer，使用自动配置兼容模式
}

package com.example.starter;

import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;

/**
 * 自动配置类 —— Starter 的"灵魂"
 *
 * 4 段式（抄就完事）：
 *   1. @AutoConfiguration          标记是自动配置类
 *   2. @ConditionalOnClass         类路径有 HelloService 才生效
 *   3. @ConditionalOnProperty      开关（hello.enabled=true）
 *   4. @EnableConfigurationProperties  绑定 HelloProperties
 *   5. @Bean @ConditionalOnMissingBean  没用户自定义才注入
 */
@AutoConfiguration
@ConditionalOnClass(HelloService.class)
@ConditionalOnProperty(prefix = "hello", name = "enabled", havingValue = "true", matchIfMissing = true)
@EnableConfigurationProperties(HelloProperties.class)
public class HelloAutoConfiguration {

    @Bean
    @ConditionalOnMissingBean
    public HelloService helloService(HelloProperties props) {
        return new HelloService(props.getSuffix());
    }
}

package com.sil.redisapp.autoconfiguration;

import com.sil.redisapp.annotations.RedisCacheableProcessor;
import com.sil.redisapp.annotations.SdlcProRedisPropertise;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.data.redis.core.RedisTemplate;

@AutoConfiguration
@ConditionalOnProperty(prefix = "sdlc.pro.redis.cache",name = "enabled",havingValue = "true")
@EnableConfigurationProperties(SdlcProRedisPropertise.class)
public class SdlcProRedisCacheAutoConfiguration {
    @Bean
    public RedisCacheableProcessor redisCacheableProcessor(
            RedisTemplate<Object,Object>redisTemplate, ApplicationContext applicationContext,
            SdlcProRedisPropertise sdlcProRedisPropertise)
    {
        return new RedisCacheableProcessor(redisTemplate,applicationContext,sdlcProRedisPropertise);
    }
}

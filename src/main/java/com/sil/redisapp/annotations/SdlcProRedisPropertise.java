package com.sil.redisapp.annotations;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;

import java.util.concurrent.TimeUnit;
@Setter
@Getter
@ConfigurationProperties(prefix = "sdlc.pro.redis.cache")
public class SdlcProRedisPropertise {
    private boolean enabled;
    private  long defaultTtl;
    private TimeUnit defaultTimeUnit = TimeUnit.SECONDS;

}

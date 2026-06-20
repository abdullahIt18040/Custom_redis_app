package com.sil.redisapp;

import com.sil.redisapp.services.ProductServices;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.data.redis.core.RedisTemplate;

@SpringBootApplication
@RequiredArgsConstructor
public class RedisAppApplication  implements CommandLineRunner {
    private final ProductServices productServices;
    private final RedisTemplate<Object,Object>redisTemplate;

    public static void main(String[] args) {

        SpringApplication.run(RedisAppApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {



//        var valops = redisTemplate.opsForValue();
//        valops.set("key","value");
        System.out.println(productServices.fetchProductById(1));
        System.out.println(productServices.fetchProductById(1));
        System.out.println(productServices.fetchProductById(1));
        Thread.sleep(17000);
        System.out.println(productServices.fetchProductById(1));

    }
}

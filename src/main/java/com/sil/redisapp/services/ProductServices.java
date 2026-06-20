package com.sil.redisapp.services;

import com.sil.redisapp.annotations.RedisCashAble;
import com.sil.redisapp.entities.Product;
import com.sil.redisapp.repositories.ProductRepo;
import jakarta.persistence.criteria.CriteriaBuilder;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.util.concurrent.TimeUnit;
@Component
class ProductKeyGen{
    public String generateKey(Integer id)
    {
        return "pid-"+id;
    }
}

@Service
@RequiredArgsConstructor
public class ProductServices {
    private final ProductRepo productRepo;
   @RedisCashAble(cacheName = "product",Key = "@productKeyGen.generateKey(#id)",ttl = 5,timeUnit = TimeUnit.SECONDS)
    public Product fetchProductById(Integer id)
    {

        return productRepo.findById(id).orElseThrow();
    }
}

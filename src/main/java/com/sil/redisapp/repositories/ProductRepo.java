package com.sil.redisapp.repositories;

import com.sil.redisapp.entities.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepo  extends JpaRepository<Product,Integer> {
}

package com.fastorderhub.domain.repository;

import com.fastorderhub.domain.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {

}

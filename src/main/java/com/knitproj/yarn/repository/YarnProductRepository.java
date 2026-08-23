package com.knitproj.yarn.repository;

import com.knitproj.yarn.domain.YarnProduct;
import org.springframework.data.jpa.repository.JpaRepository;

public interface YarnProductRepository extends JpaRepository<YarnProduct, Long> {
}
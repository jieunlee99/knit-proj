package com.knitproj.yarn.repository;

import com.knitproj.yarn.domain.YarnStock;
import org.springframework.data.jpa.repository.JpaRepository;

public interface YarnStockRepository extends JpaRepository<YarnStock, Long> {
}

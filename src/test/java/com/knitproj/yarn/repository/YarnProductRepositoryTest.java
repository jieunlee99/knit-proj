package com.knitproj.yarn.repository;

import com.knitproj.yarn.domain.YarnProduct;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class YarnProductRepositoryTest {

    @Autowired
    private YarnProductRepository yarnProductRepository;

    @Test
    void 실_상품을_저장하고_조회할_수_있다() {
        YarnProduct product = new YarnProduct(
                "Sandnes Garn",
                "Peer Gynt",
                "울 100%",
                new BigDecimal("200")
        );

        YarnProduct savedProduct = yarnProductRepository.save(product);

        YarnProduct foundProduct = yarnProductRepository
                .findById(savedProduct.getId())
                .orElseThrow();

        assertThat(foundProduct.getId()).isNotNull();
        assertThat(foundProduct.getBrand()).isEqualTo("Sandnes Garn");
        assertThat(foundProduct.getName()).isEqualTo("Peer Gynt");
        assertThat(foundProduct.getLengthPer100g())
                .isEqualByComparingTo("200");
    }
}
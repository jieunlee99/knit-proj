package com.knitproj.yarn.repository;

import com.knitproj.yarn.domain.YarnProduct;
import com.knitproj.yarn.domain.YarnStock;
import jakarta.persistence.EntityManager;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class YarnStockRepositoryTest {

    @Autowired
    private YarnProductRepository yarnProductRepository;

    @Autowired
    private YarnStockRepository yarnStockRepository;

    @Autowired
    private EntityManager entityManager;

    @Test
    void 로트별_실_재고를_저장하고_조회할_수_있다() {
        YarnProduct product = yarnProductRepository.save(new YarnProduct(
                "Sandnes Garn",
                "Peer Gynt",
                "울 100%",
                new BigDecimal("250")
        ));
        YarnStock stock = new YarnStock(
                product,
                "네이비",
                "LOT-2026-01",
                LocalDate.of(2026, 12, 17),
                new BigDecimal("180")
        );

        YarnStock savedStock = yarnStockRepository.saveAndFlush(stock);
        entityManager.clear();

        YarnStock foundStock = yarnStockRepository
                .findById(savedStock.getId())
                .orElseThrow();

        assertThat(foundStock.getId()).isNotNull();
        assertThat(foundStock.getYarnProduct().getId()).isEqualTo(product.getId());
        assertThat(foundStock.getColor()).isEqualTo("네이비");
        assertThat(foundStock.getLotNumber()).isEqualTo("LOT-2026-01");
        assertThat(foundStock.getPurchaseDate()).isEqualTo(LocalDate.of(2026, 12, 17));
        assertThat(foundStock.getRemainingWeightGrams()).isEqualByComparingTo("180");
        assertThat(foundStock.calculateRemainingLengthMeters()).isEqualByComparingTo("450");
    }
}

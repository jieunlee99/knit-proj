package com.knitproj.yarn.domain;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class YarnStockTest {

    private final YarnProduct yarnProduct = new YarnProduct(
            "Sandnes Garn",
            "Peer Gynt",
            "울 100%",
            new BigDecimal("250")
    );

    @Test
    void 로트별_실_재고를_생성할_수_있다() {
        YarnStock stock = new YarnStock(
                yarnProduct,
                "네이비",
                "LOT-2026-01",
                LocalDate.of(2026, 12, 17),
                new BigDecimal("180")
        );

        assertThat(stock.getYarnProduct()).isEqualTo(yarnProduct);
        assertThat(stock.getColor()).isEqualTo("네이비");
        assertThat(stock.getLotNumber()).isEqualTo("LOT-2026-01");
        assertThat(stock.getRemainingWeightGrams()).isEqualByComparingTo("180");
    }

    @Test
    void 보유_중량과_상품의_100g당_길이로_보유_길이를_계산한다() {
        YarnStock stock = new YarnStock(
                yarnProduct,
                "네이비",
                "LOT-2026-01",
                LocalDate.of(2026, 12, 17),
                new BigDecimal("180")
        );

        assertThat(stock.calculateRemainingLengthMeters())
                .isEqualByComparingTo("450");
    }

    @Test
    void 보유_중량이_음수이면_재고를_생성할_수_없다() {
        assertThatThrownBy(() -> new YarnStock(
                yarnProduct,
                "네이비",
                "LOT-2026-01",
                LocalDate.of(2026, 12, 17),
                new BigDecimal("-0.01")
        ))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("보유 중량은 0 이상이어야 합니다.");
    }

    @Test
    void 실_상품이_없으면_재고를_생성할_수_없다() {
        assertThatThrownBy(() -> new YarnStock(
                null,
                "네이비",
                "LOT-2026-01",
                LocalDate.of(2026, 12, 17),
                new BigDecimal("180")
        ))
                .isInstanceOf(NullPointerException.class)
                .hasMessage("실 상품은 필수입니다.");
    }
}

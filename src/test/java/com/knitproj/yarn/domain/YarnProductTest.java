package com.knitproj.yarn.domain;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class YarnProductTest {

    @Test
    void 길이가_0보다_크면_실_상품을_생성할_수_있다() {
        YarnProduct product = new YarnProduct(
                "Sandnes Garn",
                "Peer Gynt",
                "울 100%",
                new BigDecimal("200")
        );

        assertThat(product.getLengthPer100g())
                .isEqualByComparingTo("200");
    }

    @Test
    void 길이가_0이면_실_상품을_생성할_수_없다() {
        assertThatThrownBy(() -> new YarnProduct(
                "Sandnes Garn",
                "Peer Gynt",
                "울 100%",
                BigDecimal.ZERO
        )).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 실_상품_정보를_수정할_수_있다() {
        YarnProduct product = new YarnProduct(
                "Sandnes Garn",
                "Peer Gynt",
                "울 100%",
                new BigDecimal("200")
        );

        product.update(
                "Isager",
                "Alpaca 2",
                "알파카 50%, 울 50%",
                new BigDecimal("250")
        );

        assertThat(product.getBrand()).isEqualTo("Isager");
        assertThat(product.getName()).isEqualTo("Alpaca 2");
        assertThat(product.getFiberComposition()).isEqualTo("알파카 50%, 울 50%");
        assertThat(product.getLengthPer100g()).isEqualByComparingTo("250");
    }

    @Test
    void 길이가_0이면_실_상품을_수정할_수_없다() {
        YarnProduct product = new YarnProduct(
                "Sandnes Garn",
                "Peer Gynt",
                "울 100%",
                new BigDecimal("200")
        );

        assertThatThrownBy(() -> product.update(
                "Isager",
                "Alpaca 2",
                "알파카 50%, 울 50%",
                BigDecimal.ZERO
        )).isInstanceOf(IllegalArgumentException.class)
                .hasMessage("100g당 길이는 0보다 커야 합니다.");
    }
}

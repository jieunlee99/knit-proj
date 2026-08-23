package com.knitproj.yarn.application;

import com.knitproj.yarn.domain.YarnProduct;
import com.knitproj.yarn.repository.YarnProductRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class YarnProductServiceTest {

    @Mock
    private YarnProductRepository yarnProductRepository;

    @InjectMocks
    private YarnProductService yarnProductService;

    @Test
    void 실_상품을_등록할_수_있다() {
        YarnProductCreateCommand command = new YarnProductCreateCommand(
                "Sandnes Garn",
                "Peer Gynt",
                "울 100%",
                new BigDecimal("200")
        );

        yarnProductService.create(command);

        ArgumentCaptor<YarnProduct> captor =
                ArgumentCaptor.forClass(YarnProduct.class);

        verify(yarnProductRepository).save(captor.capture());

        YarnProduct savedProduct = captor.getValue();

        assertThat(savedProduct.getBrand()).isEqualTo("Sandnes Garn");
        assertThat(savedProduct.getName()).isEqualTo("Peer Gynt");
        assertThat(savedProduct.getFiberComposition()).isEqualTo("울 100%");
        assertThat(savedProduct.getLengthPer100g())
                .isEqualByComparingTo("200");
    }
}
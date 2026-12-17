package com.knitproj.yarn.application;

import com.knitproj.yarn.domain.YarnProduct;
import com.knitproj.yarn.exception.YarnProductNotFoundException;
import com.knitproj.yarn.repository.YarnProductRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Sort;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.BDDMockito.given;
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

    @Test
    void 실_상품_목록을_조회할_수_있다() {
        YarnProduct firstProduct = createProduct("Peer Gynt", "200");
        YarnProduct secondProduct = createProduct("Sunday", "235");

        given(yarnProductRepository.findAll(any(Sort.class)))
                .willReturn(List.of(firstProduct, secondProduct));

        List<YarnProduct> products = yarnProductService.getAll();

        assertThat(products).containsExactly(firstProduct, secondProduct);
    }

    @Test
    void ID로_실_상품을_조회할_수_있다() {
        YarnProduct product = createProduct("Peer Gynt", "200");

        given(yarnProductRepository.findById(1L))
                .willReturn(Optional.of(product));

        YarnProduct foundProduct = yarnProductService.getById(1L);

        assertThat(foundProduct).isSameAs(product);
    }

    @Test
    void 존재하지_않는_실_상품을_조회하면_예외가_발생한다() {
        given(yarnProductRepository.findById(999L))
                .willReturn(Optional.empty());

        assertThatThrownBy(() -> yarnProductService.getById(999L))
                .isInstanceOf(YarnProductNotFoundException.class)
                .hasMessage("실 상품을 찾을 수 없습니다. id=999");
    }

    @Test
    void 실_상품을_수정할_수_있다() {
        YarnProduct product = createProduct("Peer Gynt", "200");
        YarnProductUpdateCommand command = new YarnProductUpdateCommand(
                "Isager",
                "Alpaca 2",
                "알파카 50%, 울 50%",
                new BigDecimal("250")
        );

        given(yarnProductRepository.findById(1L))
                .willReturn(Optional.of(product));

        YarnProduct updatedProduct = yarnProductService.update(1L, command);

        assertThat(updatedProduct.getBrand()).isEqualTo("Isager");
        assertThat(updatedProduct.getName()).isEqualTo("Alpaca 2");
        assertThat(updatedProduct.getFiberComposition()).isEqualTo("알파카 50%, 울 50%");
        assertThat(updatedProduct.getLengthPer100g()).isEqualByComparingTo("250");
    }

    @Test
    void 실_상품을_삭제할_수_있다() {
        YarnProduct product = createProduct("Peer Gynt", "200");

        given(yarnProductRepository.findById(1L))
                .willReturn(Optional.of(product));

        yarnProductService.delete(1L);

        verify(yarnProductRepository).delete(product);
    }

    private YarnProduct createProduct(String name, String lengthPer100g) {
        return new YarnProduct(
                "Sandnes Garn",
                name,
                "울 100%",
                new BigDecimal(lengthPer100g)
        );
    }
}

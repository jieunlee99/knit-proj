package com.knitproj.yarn.api;

import com.knitproj.yarn.domain.YarnProduct;
import com.knitproj.yarn.repository.YarnProductRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
class YarnProductControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private YarnProductRepository yarnProductRepository;

    @Test
    void 등록된_상품이_없으면_빈_목록을_반환한다() throws Exception {
        mockMvc.perform(get("/api/yarn-products"))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$.length()").value(0));
    }

    @Test
    void 실_상품_목록을_ID_오름차순으로_조회한다() throws Exception {
        YarnProduct firstProduct = yarnProductRepository.saveAndFlush(
                createProduct("Peer Gynt", "200")
        );
        YarnProduct secondProduct = yarnProductRepository.saveAndFlush(
                createProduct("Sunday", "235")
        );

        mockMvc.perform(get("/api/yarn-products"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(firstProduct.getId()))
                .andExpect(jsonPath("$[0].name").value("Peer Gynt"))
                .andExpect(jsonPath("$[1].id").value(secondProduct.getId()))
                .andExpect(jsonPath("$[1].name").value("Sunday"));
    }

    @Test
    void ID로_실_상품을_조회한다() throws Exception {
        YarnProduct product = yarnProductRepository.saveAndFlush(
                createProduct("Peer Gynt", "200")
        );

        mockMvc.perform(get("/api/yarn-products/{id}", product.getId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(product.getId()))
                .andExpect(jsonPath("$.brand").value("Sandnes Garn"))
                .andExpect(jsonPath("$.name").value("Peer Gynt"))
                .andExpect(jsonPath("$.fiberComposition").value("울 100%"))
                .andExpect(jsonPath("$.lengthPer100g").value(200));
    }

    @Test
    void 존재하지_않는_실_상품은_404를_반환한다() throws Exception {
        mockMvc.perform(get("/api/yarn-products/{id}", 999L))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.code").value("YARN_PRODUCT_NOT_FOUND"))
                .andExpect(jsonPath("$.message")
                        .value("실 상품을 찾을 수 없습니다. id=999"));
    }

    @Test
    void 실_상품을_수정한다() throws Exception {
        YarnProduct product = yarnProductRepository.saveAndFlush(
                createProduct("Peer Gynt", "200")
        );

        mockMvc.perform(put("/api/yarn-products/{id}", product.getId())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "brand": "Isager",
                                  "name": "Alpaca 2",
                                  "fiberComposition": "알파카 50%, 울 50%",
                                  "lengthPer100g": 250
                                }
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(product.getId()))
                .andExpect(jsonPath("$.brand").value("Isager"))
                .andExpect(jsonPath("$.name").value("Alpaca 2"))
                .andExpect(jsonPath("$.fiberComposition").value("알파카 50%, 울 50%"))
                .andExpect(jsonPath("$.lengthPer100g").value(250));
    }

    @Test
    void 수정할_상품이_없으면_404를_반환한다() throws Exception {
        mockMvc.perform(put("/api/yarn-products/{id}", 999L)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "brand": "Isager",
                                  "name": "Alpaca 2",
                                  "fiberComposition": "알파카 50%, 울 50%",
                                  "lengthPer100g": 250
                                }
                                """))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.code").value("YARN_PRODUCT_NOT_FOUND"))
                .andExpect(jsonPath("$.message")
                        .value("실 상품을 찾을 수 없습니다. id=999"));
    }

    @Test
    void 유효하지_않은_정보로_실_상품을_수정할_수_없다() throws Exception {
        YarnProduct product = yarnProductRepository.saveAndFlush(
                createProduct("Peer Gynt", "200")
        );

        mockMvc.perform(put("/api/yarn-products/{id}", product.getId())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "brand": "",
                                  "name": "Alpaca 2",
                                  "fiberComposition": "알파카 50%, 울 50%",
                                  "lengthPer100g": 0
                                }
                                """))
                .andExpect(status().isBadRequest());
    }

    @Test
    void 실_상품을_삭제한다() throws Exception {
        YarnProduct product = yarnProductRepository.saveAndFlush(
                createProduct("Peer Gynt", "200")
        );

        mockMvc.perform(delete("/api/yarn-products/{id}", product.getId()))
                .andExpect(status().isNoContent());

        assertThat(yarnProductRepository.findById(product.getId())).isEmpty();
    }

    @Test
    void 삭제할_상품이_없으면_404를_반환한다() throws Exception {
        mockMvc.perform(delete("/api/yarn-products/{id}", 999L))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.code").value("YARN_PRODUCT_NOT_FOUND"))
                .andExpect(jsonPath("$.message")
                        .value("실 상품을 찾을 수 없습니다. id=999"));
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

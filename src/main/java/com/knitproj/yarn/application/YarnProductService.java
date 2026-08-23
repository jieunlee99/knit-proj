package com.knitproj.yarn.application;

import com.knitproj.yarn.domain.YarnProduct;
import com.knitproj.yarn.repository.YarnProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class YarnProductService {

    private final YarnProductRepository yarnProductRepository;

    @Transactional
    public YarnProduct create(YarnProductCreateCommand command) {
        YarnProduct product = new YarnProduct(
                command.brand(),
                command.name(),
                command.fiberComposition(),
                command.lengthPer100g()
        );

        return yarnProductRepository.save(product);
    }
}
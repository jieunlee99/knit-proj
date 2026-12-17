package com.knitproj.yarn.application;

import com.knitproj.yarn.domain.YarnProduct;
import com.knitproj.yarn.exception.YarnProductNotFoundException;
import com.knitproj.yarn.repository.YarnProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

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

    public List<YarnProduct> getAll() {
        return yarnProductRepository.findAll(Sort.by(Sort.Direction.ASC, "id"));
    }

    public YarnProduct getById(Long id) {
        return yarnProductRepository.findById(id)
                .orElseThrow(() -> new YarnProductNotFoundException(id));
    }

    @Transactional
    public YarnProduct update(Long id, YarnProductUpdateCommand command) {
        YarnProduct product = getById(id);

        product.update(
                command.brand(),
                command.name(),
                command.fiberComposition(),
                command.lengthPer100g()
        );

        return product;
    }

    @Transactional
    public void delete(Long id) {
        YarnProduct product = getById(id);
        yarnProductRepository.delete(product);
    }
}

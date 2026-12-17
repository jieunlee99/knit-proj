package com.knitproj.yarn.api;

import com.knitproj.yarn.application.YarnProductService;
import com.knitproj.yarn.domain.YarnProduct;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/yarn-products")
public class YarnProductController {

    private final YarnProductService yarnProductService;

    @PostMapping
    public ResponseEntity<YarnProductResponse> create(
            @Valid @RequestBody YarnProductCreateRequest request
    ) {
        YarnProduct product = yarnProductService.create(request.toCommand());

        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(product.getId())
                .toUri();

        return ResponseEntity
                .created(location)
                .body(YarnProductResponse.from(product));
    }

    @GetMapping
    public ResponseEntity<List<YarnProductResponse>> getAll() {
        List<YarnProductResponse> response = yarnProductService.getAll()
                .stream()
                .map(YarnProductResponse::from)
                .toList();

        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<YarnProductResponse> getById(@PathVariable Long id) {
        YarnProduct product = yarnProductService.getById(id);

        return ResponseEntity.ok(YarnProductResponse.from(product));
    }

    @PutMapping("/{id}")
    public ResponseEntity<YarnProductResponse> update(
            @PathVariable Long id,
            @Valid @RequestBody YarnProductUpdateRequest request
    ) {
        YarnProduct product = yarnProductService.update(id, request.toCommand());

        return ResponseEntity.ok(YarnProductResponse.from(product));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        yarnProductService.delete(id);

        return ResponseEntity.noContent().build();
    }
}

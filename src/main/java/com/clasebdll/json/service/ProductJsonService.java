package com.clasebdll.json.service;

import com.clasebdll.json.model.json.ProductJson;
import com.clasebdll.json.repository.ProductJsonRepository;
import org.springframework.stereotype.Service;

import java.util.UUID;

import java.util.UUID;

@Service
public class ProductJsonService {
    private final ProductJsonRepository productJsonRepository;

    public ProductJsonService(ProductJsonRepository productJsonRepository) {
        this.productJsonRepository = productJsonRepository;
    }

    public ProductJson save(ProductJson productJson) {
        return productJsonRepository.save(productJson);
    }

    public Iterable<ProductJson> saveAll(Iterable<ProductJson> productJsonIterable) {
        return productJsonRepository.saveAll(productJsonIterable);
    }

    public ProductJson findById(Long id) {
        return productJsonRepository.findById(id).orElseThrow(() -> new RuntimeException("There's not a product with that id."));
    }

}

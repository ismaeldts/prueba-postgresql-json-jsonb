package com.clasebdll.json.service;

import com.clasebdll.json.model.json.ProductJsonB;
import com.clasebdll.json.repository.ProductJsonBRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductJsonBService {
    private static final Logger log = LoggerFactory.getLogger(ProductJsonBService.class);
    private final ProductJsonBRepository productJsonBRepository;

    public ProductJsonBService(ProductJsonBRepository productJsonBRepository) {
        this.productJsonBRepository = productJsonBRepository;
    }

    @CacheEvict(value = {"productJsonB", "productsByMarca"}, allEntries = true)
    public ProductJsonB save(ProductJsonB productJsonB) {
        log.info("Guardando producto en BD y limpiando caché");
        return productJsonBRepository.save(productJsonB);
    }

    @CacheEvict(value = {"productJsonB", "productsByMarca"}, allEntries = true)
    public Iterable<ProductJsonB> saveAll(Iterable<ProductJsonB> productJsonBIterable) {
        log.info("Guardando múltiples productos en BD y limpiando caché");
        return productJsonBRepository.saveAll(productJsonBIterable);
    }

    @Cacheable(value = "productJsonB", key = "#id")
    public ProductJsonB findById(Long id) {
        log.info("Consultando producto ID {} desde PostgreSQL (no está en caché)", id);
        return productJsonBRepository.findById(id).orElseThrow(() -> new RuntimeException("There's not a product with that id."));
    }

    @Cacheable(value = "productsByMarca", key = "#marca")
    public List<ProductJsonB> findByMarca(String marca) {
        log.info("Consultando productos marca '{}' desde PostgreSQL (no está en caché)", marca);
        return productJsonBRepository.findByMarca(marca);
    }
}

package com.clasebdll.json.controller;

import com.clasebdll.json.model.json.ProductJson;
import com.clasebdll.json.service.ProductJsonService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/products-json")
@Tag(name = "ProductJson", description = "API para gestión de productos con atributos JSON")
public class ProductJsonController {
    private final ProductJsonService productJsonService;

    public ProductJsonController(ProductJsonService productJsonService) {
        this.productJsonService = productJsonService;
    }

    @PostMapping
    @Operation(summary = "Crear producto", description = "Crea un nuevo producto con atributos JSON")
    public ResponseEntity<ProductJson> save(@RequestBody ProductJson productJson) {
        return ResponseEntity.ok(productJsonService.save(productJson));
    }

    @PostMapping("/batch")
    @Operation(summary = "Crear múltiples productos", description = "Crea varios productos con atributos JSON")
    public ResponseEntity<Iterable<ProductJson>> saveAll(@RequestBody Iterable<ProductJson> productJsonIterable) {
        return ResponseEntity.ok(productJsonService.saveAll(productJsonIterable));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener producto por ID", description = "Obtiene un producto específico por su ID")
    public ResponseEntity<ProductJson> findById(@PathVariable Long id) {
        return ResponseEntity.ok(productJsonService.findById(id));
    }
}

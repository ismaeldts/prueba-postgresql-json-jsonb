package com.clasebdll.json.controller;

import com.clasebdll.json.model.json.ProductJsonB;
import com.clasebdll.json.service.ProductJsonBService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/products-jsonb")
@Tag(name = "ProductJsonB", description = "API para gestión de productos con atributos JSONB")
public class ProductJsonBController {
    private final ProductJsonBService productJsonBService;

    public ProductJsonBController(ProductJsonBService productJsonBService) {
        this.productJsonBService = productJsonBService;
    }

    @PostMapping
    @Operation(summary = "Crear producto", description = "Crea un nuevo producto con atributos JSONB")
    public ResponseEntity<ProductJsonB> save(@RequestBody ProductJsonB productJsonB) {
        return ResponseEntity.ok(productJsonBService.save(productJsonB));
    }

    @PostMapping("/batch")
    @Operation(summary = "Crear múltiples productos", description = "Crea varios productos con atributos JSONB")
    public ResponseEntity<Iterable<ProductJsonB>> saveAll(@RequestBody List<ProductJsonB> productJsonBIterable) {
        return ResponseEntity.ok(productJsonBService.saveAll(productJsonBIterable));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener producto por ID", description = "Obtiene un producto específico por su ID")
    public ResponseEntity<ProductJsonB> findById(@PathVariable Long id) {
        return ResponseEntity.ok(productJsonBService.findById(id));
    }

    @GetMapping("/marca/{marca}")
    @Operation(summary = "Buscar productos por marca", description = "Busca productos filtrando por marca en atributos JSONB")
    public ResponseEntity<List<ProductJsonB>> findByMarca(@PathVariable String marca) {
        return ResponseEntity.ok(productJsonBService.findByMarca(marca));
    }
}

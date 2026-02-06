package org.example.nord.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.nord.dto.ProductTypeDto;
import org.example.nord.service.ProductTypeService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/product-types")
@RequiredArgsConstructor
@Tag(name = "Виды продукции", description = "Управление видами продукции (сорта груш и яблок)")
public class ProductTypeController {

    private final ProductTypeService productTypeService;

    @GetMapping
    @Operation(summary = "Получить список всех видов продукции")
    public ResponseEntity<List<ProductTypeDto>> getAll() {
        return ResponseEntity.ok(productTypeService.findAll());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Получить вид продукции по ID")
    public ResponseEntity<ProductTypeDto> getById(@PathVariable Long id) {
        return ResponseEntity.ok(productTypeService.findById(id));
    }

    @PostMapping
    @Operation(summary = "Создать новый вид продукции")
    public ResponseEntity<ProductTypeDto> create(@Valid @RequestBody ProductTypeDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(productTypeService.create(dto));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Обновить вид продукции")
    public ResponseEntity<ProductTypeDto> update(@PathVariable Long id, @Valid @RequestBody ProductTypeDto dto) {
        return ResponseEntity.ok(productTypeService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Удалить вид продукции")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        productTypeService.delete(id);
        return ResponseEntity.noContent().build();
    }
}

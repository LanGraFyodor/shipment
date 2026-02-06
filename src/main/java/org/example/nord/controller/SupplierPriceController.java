package org.example.nord.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.nord.dto.SupplierPriceDto;
import org.example.nord.service.SupplierPriceService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/supplier-prices")
@RequiredArgsConstructor
@Tag(name = "Цены поставщиков", description = "Управление ценами поставщиков на виды продукции")
public class SupplierPriceController {

    private final SupplierPriceService supplierPriceService;

    @GetMapping
    @Operation(summary = "Получить все цены")
    public ResponseEntity<List<SupplierPriceDto>> getAll() {
        return ResponseEntity.ok(supplierPriceService.findAll());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Получить цену по ID")
    public ResponseEntity<SupplierPriceDto> getById(@PathVariable Long id) {
        return ResponseEntity.ok(supplierPriceService.findById(id));
    }

    @GetMapping("/supplier/{supplierId}")
    @Operation(summary = "Получить все цены поставщика")
    public ResponseEntity<List<SupplierPriceDto>> getBySupplierId(@PathVariable Long supplierId) {
        return ResponseEntity.ok(supplierPriceService.findBySupplierId(supplierId));
    }

    @PostMapping
    @Operation(summary = "Установить цену поставщика на продукт")
    public ResponseEntity<SupplierPriceDto> create(@Valid @RequestBody SupplierPriceDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(supplierPriceService.create(dto));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Обновить цену")
    public ResponseEntity<SupplierPriceDto> update(@PathVariable Long id, @Valid @RequestBody SupplierPriceDto dto) {
        return ResponseEntity.ok(supplierPriceService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Удалить цену")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        supplierPriceService.delete(id);
        return ResponseEntity.noContent().build();
    }
}

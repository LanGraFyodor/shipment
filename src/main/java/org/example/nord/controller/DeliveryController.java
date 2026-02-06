package org.example.nord.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.nord.dto.DeliveryCreateDto;
import org.example.nord.dto.DeliveryResponseDto;
import org.example.nord.service.DeliveryService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/deliveries")
@RequiredArgsConstructor
@Tag(name = "Поставки", description = "Приёмка и управление поставками")
public class DeliveryController {

    private final DeliveryService deliveryService;

    @GetMapping
    @Operation(summary = "Получить список всех поставок")
    public ResponseEntity<List<DeliveryResponseDto>> getAll() {
        return ResponseEntity.ok(deliveryService.findAll());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Получить поставку по ID")
    public ResponseEntity<DeliveryResponseDto> getById(@PathVariable Long id) {
        return ResponseEntity.ok(deliveryService.findById(id));
    }

    @PostMapping
    @Operation(summary = "Создать поставку (приёмка)", description = "Создаёт новую поставку с автоматическим расчётом стоимости по актуальным ценам поставщика")
    public ResponseEntity<DeliveryResponseDto> create(@Valid @RequestBody DeliveryCreateDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(deliveryService.create(dto));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Удалить поставку")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        deliveryService.delete(id);
        return ResponseEntity.noContent().build();
    }
}

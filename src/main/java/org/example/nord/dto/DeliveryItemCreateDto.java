package org.example.nord.dto;

import jakarta.validation.constraints.*;
import lombok.*;

import java.math.BigDecimal;

/**
 * DTO для создания позиции поставки
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DeliveryItemCreateDto {

    @NotNull(message = "ID вида продукции обязателен")
    private Long productTypeId;

    @NotNull(message = "Вес обязателен")
    @DecimalMin(value = "0.01", message = "Вес должен быть больше 0")
    private BigDecimal weightKg;
}

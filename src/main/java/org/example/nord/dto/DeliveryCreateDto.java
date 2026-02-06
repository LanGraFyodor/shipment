package org.example.nord.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import lombok.*;

import java.util.List;

/**
 * DTO для создания поставки (приёмка)
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DeliveryCreateDto {

    @NotNull(message = "ID поставщика обязателен")
    private Long supplierId;

    @Size(max = 100, message = "Номер документа не должен превышать 100 символов")
    private String documentNumber;

    @NotEmpty(message = "Поставка должна содержать хотя бы одну позицию")
    @Valid
    private List<DeliveryItemCreateDto> items;
}

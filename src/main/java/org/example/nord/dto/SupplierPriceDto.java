package org.example.nord.dto;

import jakarta.validation.constraints.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SupplierPriceDto {

    private Long id;

    @NotNull(message = "ID поставщика обязателен")
    private Long supplierId;

    private String supplierName;

    @NotNull(message = "ID вида продукции обязателен")
    private Long productTypeId;

    private String productTypeName;

    @NotNull(message = "Цена обязательна")
    @DecimalMin(value = "0.01", message = "Цена должна быть больше 0")
    private BigDecimal pricePerKg;

    @NotNull(message = "Дата начала действия обязательна")
    private LocalDate validFrom;

    @NotNull(message = "Дата окончания действия обязательна")
    private LocalDate validUntil;
}

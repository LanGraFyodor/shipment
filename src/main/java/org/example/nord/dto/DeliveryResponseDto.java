package org.example.nord.dto;

import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * DTO для ответа с деталями поставки
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DeliveryResponseDto {

    private Long id;
    private Long supplierId;
    private String supplierName;
    private LocalDateTime deliveryDate;
    private String documentNumber;
    private List<DeliveryItemResponseDto> items;
    private BigDecimal totalWeightKg;
    private BigDecimal totalCost;
}

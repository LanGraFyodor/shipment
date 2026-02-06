package org.example.nord.dto;

import lombok.*;

import java.math.BigDecimal;

/**
 * DTO для позиции поставки в ответе
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DeliveryItemResponseDto {

    private Long id;
    private Long productTypeId;
    private String productTypeName;
    private String productCategory;
    private BigDecimal weightKg;
    private BigDecimal pricePerKg;
    private BigDecimal totalCost;
}

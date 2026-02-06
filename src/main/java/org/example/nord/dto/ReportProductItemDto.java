package org.example.nord.dto;

import lombok.*;

import java.math.BigDecimal;

/**
 * Элемент отчёта - вид продукции с итогами
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ReportProductItemDto {

    private Long productTypeId;
    private String productTypeName;
    private String productCategory;
    private BigDecimal totalWeightKg;
    private BigDecimal totalCost;
}

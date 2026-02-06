package org.example.nord.dto;

import lombok.*;

import java.math.BigDecimal;
import java.util.List;

/**
 * Элемент отчёта - поставщик с итогами по продукции
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ReportSupplierDto {

    private Long supplierId;
    private String supplierName;
    private List<ReportProductItemDto> products;
    private BigDecimal totalWeightKg;
    private BigDecimal totalCost;
}

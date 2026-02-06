package org.example.nord.dto;

import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

/**
 * Полный отчёт по поставкам за период
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ReportResponseDto {

    private LocalDate periodFrom;
    private LocalDate periodTo;
    private List<ReportSupplierDto> suppliers;
    private BigDecimal grandTotalWeightKg;
    private BigDecimal grandTotalCost;
}

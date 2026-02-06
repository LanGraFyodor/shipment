package org.example.nord.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.example.nord.dto.ReportResponseDto;
import org.example.nord.service.ReportService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@RestController
@RequestMapping("/api/reports")
@RequiredArgsConstructor
@Tag(name = "Отчёты", description = "Формирование отчётов по поставкам")
public class ReportController {

    private final ReportService reportService;

    @GetMapping("/deliveries")
    @Operation(summary = "Отчёт по поставкам за период", description = "Показывает поступление видов продукции по поставщикам с итогами по весу и стоимости")
    public ResponseEntity<ReportResponseDto> getDeliveriesReport(
            @Parameter(description = "Начало периода (YYYY-MM-DD)", example = "2026-01-01") @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate from,

            @Parameter(description = "Конец периода (YYYY-MM-DD)", example = "2026-12-31") @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate to) {

        if (from.isAfter(to)) {
            throw new RuntimeException("Дата начала периода не может быть позже даты окончания");
        }

        return ResponseEntity.ok(reportService.generateReport(from, to));
    }
}

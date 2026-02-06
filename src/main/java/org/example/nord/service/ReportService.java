package org.example.nord.service;

import lombok.RequiredArgsConstructor;
import org.example.nord.dto.*;
import org.example.nord.entity.*;
import org.example.nord.repository.DeliveryRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ReportService {

    private final DeliveryRepository deliveryRepository;

    /**
     * Формирование отчёта по поставкам за период
     * Группировка: Поставщик -> Вид продукции -> Итоги по весу и стоимости
     */
    @Transactional(readOnly = true)
    public ReportResponseDto generateReport(LocalDate from, LocalDate to) {
        LocalDateTime fromDateTime = from.atStartOfDay();
        LocalDateTime toDateTime = to.atTime(LocalTime.MAX);

        List<Delivery> deliveries = deliveryRepository.findByPeriod(fromDateTime, toDateTime);

        // Группировка по поставщикам
        Map<Supplier, List<Delivery>> deliveriesBySupplier = deliveries.stream()
                .collect(Collectors.groupingBy(Delivery::getSupplier));

        List<ReportSupplierDto> supplierReports = new ArrayList<>();
        BigDecimal grandTotalWeight = BigDecimal.ZERO;
        BigDecimal grandTotalCost = BigDecimal.ZERO;

        for (Map.Entry<Supplier, List<Delivery>> entry : deliveriesBySupplier.entrySet()) {
            Supplier supplier = entry.getKey();
            List<Delivery> supplierDeliveries = entry.getValue();

            // Сбор всех позиций поставок поставщика
            List<DeliveryItem> allItems = supplierDeliveries.stream()
                    .flatMap(d -> d.getItems().stream())
                    .collect(Collectors.toList());

            // Группировка по виду продукции
            Map<ProductType, List<DeliveryItem>> itemsByProduct = allItems.stream()
                    .collect(Collectors.groupingBy(DeliveryItem::getProductType));

            List<ReportProductItemDto> productReports = new ArrayList<>();
            BigDecimal supplierTotalWeight = BigDecimal.ZERO;
            BigDecimal supplierTotalCost = BigDecimal.ZERO;

            for (Map.Entry<ProductType, List<DeliveryItem>> productEntry : itemsByProduct.entrySet()) {
                ProductType productType = productEntry.getKey();
                List<DeliveryItem> items = productEntry.getValue();

                BigDecimal productWeight = items.stream()
                        .map(DeliveryItem::getWeightKg)
                        .reduce(BigDecimal.ZERO, BigDecimal::add);

                BigDecimal productCost = items.stream()
                        .map(DeliveryItem::getTotalCost)
                        .reduce(BigDecimal.ZERO, BigDecimal::add);

                productReports.add(ReportProductItemDto.builder()
                        .productTypeId(productType.getId())
                        .productTypeName(productType.getName())
                        .productCategory(productType.getCategory().getDisplayName())
                        .totalWeightKg(productWeight)
                        .totalCost(productCost)
                        .build());

                supplierTotalWeight = supplierTotalWeight.add(productWeight);
                supplierTotalCost = supplierTotalCost.add(productCost);
            }

            // Сортировка продуктов по названию
            productReports.sort(Comparator.comparing(ReportProductItemDto::getProductTypeName));

            supplierReports.add(ReportSupplierDto.builder()
                    .supplierId(supplier.getId())
                    .supplierName(supplier.getName())
                    .products(productReports)
                    .totalWeightKg(supplierTotalWeight)
                    .totalCost(supplierTotalCost)
                    .build());

            grandTotalWeight = grandTotalWeight.add(supplierTotalWeight);
            grandTotalCost = grandTotalCost.add(supplierTotalCost);
        }

        // Сортировка поставщиков по названию
        supplierReports.sort(Comparator.comparing(ReportSupplierDto::getSupplierName));

        return ReportResponseDto.builder()
                .periodFrom(from)
                .periodTo(to)
                .suppliers(supplierReports)
                .grandTotalWeightKg(grandTotalWeight)
                .grandTotalCost(grandTotalCost)
                .build();
    }
}

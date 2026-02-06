package org.example.nord.service;

import lombok.RequiredArgsConstructor;
import org.example.nord.dto.*;
import org.example.nord.entity.*;
import org.example.nord.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class DeliveryService {

    private final DeliveryRepository deliveryRepository;
    private final SupplierRepository supplierRepository;
    private final ProductTypeRepository productTypeRepository;
    private final SupplierPriceService supplierPriceService;

    @Transactional(readOnly = true)
    public List<DeliveryResponseDto> findAll() {
        return deliveryRepository.findAllWithDetails().stream()
                .map(this::toResponseDto)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public DeliveryResponseDto findById(Long id) {
        return deliveryRepository.findByIdWithDetails(id)
                .map(this::toResponseDto)
                .orElseThrow(() -> new RuntimeException("Поставка с ID " + id + " не найдена"));
    }

    /**
     * Создание поставки (приёмка) с автоматическим расчётом стоимости
     */
    @Transactional
    public DeliveryResponseDto create(DeliveryCreateDto dto) {
        Supplier supplier = supplierRepository.findById(dto.getSupplierId())
                .orElseThrow(() -> new RuntimeException("Поставщик с ID " + dto.getSupplierId() + " не найден"));

        LocalDateTime deliveryDate = LocalDateTime.now();
        LocalDate priceDate = deliveryDate.toLocalDate();

        Delivery delivery = Delivery.builder()
                .supplier(supplier)
                .deliveryDate(deliveryDate)
                .documentNumber(dto.getDocumentNumber())
                .build();

        for (DeliveryItemCreateDto itemDto : dto.getItems()) {
            ProductType productType = productTypeRepository.findById(itemDto.getProductTypeId())
                    .orElseThrow(() -> new RuntimeException(
                            "Вид продукции с ID " + itemDto.getProductTypeId() + " не найден"));

            SupplierPrice supplierPrice = supplierPriceService
                    .findActivePrice(supplier.getId(), productType.getId(), priceDate)
                    .orElseThrow(() -> new RuntimeException(
                            "Не найдена актуальная цена поставщика '" + supplier.getName() +
                                    "' на продукт '" + productType.getName() + "' на дату " + priceDate));

            BigDecimal totalCost = itemDto.getWeightKg().multiply(supplierPrice.getPricePerKg());

            DeliveryItem item = DeliveryItem.builder()
                    .productType(productType)
                    .supplierPrice(supplierPrice)
                    .weightKg(itemDto.getWeightKg())
                    .totalCost(totalCost)
                    .build();

            delivery.addItem(item);
        }

        return toResponseDto(deliveryRepository.save(delivery));
    }

    @Transactional
    public void delete(Long id) {
        if (!deliveryRepository.existsById(id)) {
            throw new RuntimeException("Поставка с ID " + id + " не найдена");
        }
        deliveryRepository.deleteById(id);
    }

    private DeliveryResponseDto toResponseDto(Delivery delivery) {
        List<DeliveryItemResponseDto> items = delivery.getItems().stream()
                .map(this::toItemResponseDto)
                .collect(Collectors.toList());

        BigDecimal totalWeight = items.stream()
                .map(DeliveryItemResponseDto::getWeightKg)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal totalCost = items.stream()
                .map(DeliveryItemResponseDto::getTotalCost)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        return DeliveryResponseDto.builder()
                .id(delivery.getId())
                .supplierId(delivery.getSupplier().getId())
                .supplierName(delivery.getSupplier().getName())
                .deliveryDate(delivery.getDeliveryDate())
                .documentNumber(delivery.getDocumentNumber())
                .items(items)
                .totalWeightKg(totalWeight)
                .totalCost(totalCost)
                .build();
    }

    private DeliveryItemResponseDto toItemResponseDto(DeliveryItem item) {
        return DeliveryItemResponseDto.builder()
                .id(item.getId())
                .productTypeId(item.getProductType().getId())
                .productTypeName(item.getProductType().getName())
                .productCategory(item.getProductType().getCategory().getDisplayName())
                .weightKg(item.getWeightKg())
                .pricePerKg(item.getSupplierPrice().getPricePerKg())
                .totalCost(item.getTotalCost())
                .build();
    }
}

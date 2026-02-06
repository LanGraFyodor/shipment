package org.example.nord.service;

import lombok.RequiredArgsConstructor;
import org.example.nord.dto.SupplierPriceDto;
import org.example.nord.entity.ProductType;
import org.example.nord.entity.Supplier;
import org.example.nord.entity.SupplierPrice;
import org.example.nord.repository.ProductTypeRepository;
import org.example.nord.repository.SupplierPriceRepository;
import org.example.nord.repository.SupplierRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class SupplierPriceService {

    private final SupplierPriceRepository supplierPriceRepository;
    private final SupplierRepository supplierRepository;
    private final ProductTypeRepository productTypeRepository;

    @Transactional(readOnly = true)
    public List<SupplierPriceDto> findAll() {
        return supplierPriceRepository.findAllWithDetails().stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public SupplierPriceDto findById(Long id) {
        return supplierPriceRepository.findById(id)
                .map(this::toDto)
                .orElseThrow(() -> new RuntimeException("Цена с ID " + id + " не найдена"));
    }

    @Transactional(readOnly = true)
    public List<SupplierPriceDto> findBySupplierId(Long supplierId) {
        return supplierPriceRepository.findBySupplierId(supplierId).stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public Optional<SupplierPrice> findActivePrice(Long supplierId, Long productTypeId, LocalDate date) {
        return supplierPriceRepository.findActivePriceFirst(supplierId, productTypeId, date);
    }

    @Transactional
    public SupplierPriceDto create(SupplierPriceDto dto) {
        Supplier supplier = supplierRepository.findById(dto.getSupplierId())
                .orElseThrow(() -> new RuntimeException("Поставщик с ID " + dto.getSupplierId() + " не найден"));

        ProductType productType = productTypeRepository.findById(dto.getProductTypeId())
                .orElseThrow(() -> new RuntimeException("Вид продукции с ID " + dto.getProductTypeId() + " не найден"));

        if (dto.getValidFrom().isAfter(dto.getValidUntil())) {
            throw new RuntimeException("Дата начала не может быть позже даты окончания");
        }

        SupplierPrice price = SupplierPrice.builder()
                .supplier(supplier)
                .productType(productType)
                .pricePerKg(dto.getPricePerKg())
                .validFrom(dto.getValidFrom())
                .validUntil(dto.getValidUntil())
                .build();

        return toDto(supplierPriceRepository.save(price));
    }

    @Transactional
    public SupplierPriceDto update(Long id, SupplierPriceDto dto) {
        SupplierPrice price = supplierPriceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Цена с ID " + id + " не найдена"));

        if (dto.getValidFrom().isAfter(dto.getValidUntil())) {
            throw new RuntimeException("Дата начала не может быть позже даты окончания");
        }

        price.setPricePerKg(dto.getPricePerKg());
        price.setValidFrom(dto.getValidFrom());
        price.setValidUntil(dto.getValidUntil());

        return toDto(supplierPriceRepository.save(price));
    }

    @Transactional
    public void delete(Long id) {
        if (!supplierPriceRepository.existsById(id)) {
            throw new RuntimeException("Цена с ID " + id + " не найдена");
        }
        supplierPriceRepository.deleteById(id);
    }

    private SupplierPriceDto toDto(SupplierPrice entity) {
        return SupplierPriceDto.builder()
                .id(entity.getId())
                .supplierId(entity.getSupplier().getId())
                .supplierName(entity.getSupplier().getName())
                .productTypeId(entity.getProductType().getId())
                .productTypeName(entity.getProductType().getName())
                .pricePerKg(entity.getPricePerKg())
                .validFrom(entity.getValidFrom())
                .validUntil(entity.getValidUntil())
                .build();
    }
}

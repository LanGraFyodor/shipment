package org.example.nord.service;

import lombok.RequiredArgsConstructor;
import org.example.nord.dto.SupplierDto;
import org.example.nord.entity.Supplier;
import org.example.nord.repository.SupplierRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class SupplierService {

    private final SupplierRepository supplierRepository;

    @Transactional(readOnly = true)
    public List<SupplierDto> findAll() {
        return supplierRepository.findAll().stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public SupplierDto findById(Long id) {
        return supplierRepository.findById(id)
                .map(this::toDto)
                .orElseThrow(() -> new RuntimeException("Поставщик с ID " + id + " не найден"));
    }

    @Transactional
    public SupplierDto create(SupplierDto dto) {
        Supplier supplier = Supplier.builder()
                .name(dto.getName())
                .contactInfo(dto.getContactInfo())
                .build();
        return toDto(supplierRepository.save(supplier));
    }

    @Transactional
    public SupplierDto update(Long id, SupplierDto dto) {
        Supplier supplier = supplierRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Поставщик с ID " + id + " не найден"));

        supplier.setName(dto.getName());
        supplier.setContactInfo(dto.getContactInfo());

        return toDto(supplierRepository.save(supplier));
    }

    @Transactional
    public void delete(Long id) {
        if (!supplierRepository.existsById(id)) {
            throw new RuntimeException("Поставщик с ID " + id + " не найден");
        }
        supplierRepository.deleteById(id);
    }

    private SupplierDto toDto(Supplier entity) {
        return SupplierDto.builder()
                .id(entity.getId())
                .name(entity.getName())
                .contactInfo(entity.getContactInfo())
                .build();
    }
}

package org.example.nord.service;

import lombok.RequiredArgsConstructor;
import org.example.nord.dto.ProductTypeDto;
import org.example.nord.entity.ProductType;
import org.example.nord.repository.ProductTypeRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProductTypeService {

    private final ProductTypeRepository productTypeRepository;

    @Transactional(readOnly = true)
    public List<ProductTypeDto> findAll() {
        return productTypeRepository.findAll().stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public ProductTypeDto findById(Long id) {
        return productTypeRepository.findById(id)
                .map(this::toDto)
                .orElseThrow(() -> new RuntimeException("Вид продукции с ID " + id + " не найден"));
    }

    @Transactional
    public ProductTypeDto create(ProductTypeDto dto) {
        ProductType productType = ProductType.builder()
                .name(dto.getName())
                .category(dto.getCategory())
                .build();
        return toDto(productTypeRepository.save(productType));
    }

    @Transactional
    public ProductTypeDto update(Long id, ProductTypeDto dto) {
        ProductType productType = productTypeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Вид продукции с ID " + id + " не найден"));

        productType.setName(dto.getName());
        productType.setCategory(dto.getCategory());

        return toDto(productTypeRepository.save(productType));
    }

    @Transactional
    public void delete(Long id) {
        if (!productTypeRepository.existsById(id)) {
            throw new RuntimeException("Вид продукции с ID " + id + " не найден");
        }
        productTypeRepository.deleteById(id);
    }

    private ProductTypeDto toDto(ProductType entity) {
        return ProductTypeDto.builder()
                .id(entity.getId())
                .name(entity.getName())
                .category(entity.getCategory())
                .build();
    }
}

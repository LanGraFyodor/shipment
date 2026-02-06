package org.example.nord.repository;

import org.example.nord.entity.ProductCategory;
import org.example.nord.entity.ProductType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductTypeRepository extends JpaRepository<ProductType, Long> {
    List<ProductType> findByCategory(ProductCategory category);
}

package org.example.nord.repository;

import org.example.nord.entity.SupplierPrice;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface SupplierPriceRepository extends JpaRepository<SupplierPrice, Long> {

    /**
     * Найти актуальную цену поставщика на продукт на указанную дату
     */
    @Query("SELECT sp FROM SupplierPrice sp " +
            "WHERE sp.supplier.id = :supplierId " +
            "AND sp.productType.id = :productTypeId " +
            "AND sp.validFrom <= :date " +
            "AND sp.validUntil >= :date " +
            "ORDER BY sp.validFrom DESC")
    List<SupplierPrice> findActivePrice(
            @Param("supplierId") Long supplierId,
            @Param("productTypeId") Long productTypeId,
            @Param("date") LocalDate date);

    /**
     * Найти все цены поставщика
     */
    @Query("SELECT sp FROM SupplierPrice sp " +
            "JOIN FETCH sp.productType " +
            "WHERE sp.supplier.id = :supplierId " +
            "ORDER BY sp.validFrom DESC")
    List<SupplierPrice> findBySupplierId(@Param("supplierId") Long supplierId);

    /**
     * Найти все цены с подгрузкой связей
     */
    @Query("SELECT sp FROM SupplierPrice sp " +
            "JOIN FETCH sp.supplier " +
            "JOIN FETCH sp.productType " +
            "ORDER BY sp.supplier.name, sp.productType.name")
    List<SupplierPrice> findAllWithDetails();

    default Optional<SupplierPrice> findActivePriceFirst(Long supplierId, Long productTypeId, LocalDate date) {
        List<SupplierPrice> prices = findActivePrice(supplierId, productTypeId, date);
        return prices.isEmpty() ? Optional.empty() : Optional.of(prices.get(0));
    }
}

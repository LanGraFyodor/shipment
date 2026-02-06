package org.example.nord.repository;

import org.example.nord.entity.Delivery;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface DeliveryRepository extends JpaRepository<Delivery, Long> {

    /**
     * Найти поставки за период с подгрузкой связей
     */
    @Query("SELECT DISTINCT d FROM Delivery d " +
            "JOIN FETCH d.supplier " +
            "LEFT JOIN FETCH d.items i " +
            "LEFT JOIN FETCH i.productType " +
            "LEFT JOIN FETCH i.supplierPrice " +
            "WHERE d.deliveryDate >= :from AND d.deliveryDate <= :to " +
            "ORDER BY d.deliveryDate")
    List<Delivery> findByPeriod(
            @Param("from") LocalDateTime from,
            @Param("to") LocalDateTime to);

    /**
     * Найти поставку по ID с подгрузкой всех связей
     */
    @Query("SELECT d FROM Delivery d " +
            "JOIN FETCH d.supplier " +
            "LEFT JOIN FETCH d.items i " +
            "LEFT JOIN FETCH i.productType " +
            "LEFT JOIN FETCH i.supplierPrice " +
            "WHERE d.id = :id")
    Optional<Delivery> findByIdWithDetails(@Param("id") Long id);

    /**
     * Найти все поставки с подгрузкой связей
     */
    @Query("SELECT DISTINCT d FROM Delivery d " +
            "JOIN FETCH d.supplier " +
            "LEFT JOIN FETCH d.items i " +
            "LEFT JOIN FETCH i.productType " +
            "ORDER BY d.deliveryDate DESC")
    List<Delivery> findAllWithDetails();
}

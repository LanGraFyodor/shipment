package org.example.nord.config;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.nord.entity.*;
import org.example.nord.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

/**
 * Инициализация начальных данных при запуске приложения
 */
@Component
@RequiredArgsConstructor
@Slf4j
public class DataInitializer implements CommandLineRunner {

    private final SupplierRepository supplierRepository;
    private final ProductTypeRepository productTypeRepository;
    private final SupplierPriceRepository supplierPriceRepository;

    @Override
    @Transactional
    public void run(String... args) {
        if (supplierRepository.count() > 0) {
            log.info("Данные уже существуют, инициализация пропущена");
            return;
        }

        log.info("Инициализация начальных данных...");

        // Создание поставщиков
        Supplier supplier1 = supplierRepository.save(Supplier.builder()
                .name("Фруктовый мир")
                .contactInfo("г. Москва, ул. Садовая, д. 10, тел. +7(495)123-45-67")
                .build());

        Supplier supplier2 = supplierRepository.save(Supplier.builder()
                .name("АгроПоставка")
                .contactInfo("г. Краснодар, ул. Фермерская, д. 5, тел. +7(861)987-65-43")
                .build());

        Supplier supplier3 = supplierRepository.save(Supplier.builder()
                .name("ЮгФрукт")
                .contactInfo("г. Ростов-на-Дону, пр. Ленина, д. 100, тел. +7(863)555-12-34")
                .build());

        log.info("Создано {} поставщиков", 3);

        // Создание видов продукции (2 груши + 2 яблока)
        ProductType pear1 = productTypeRepository.save(ProductType.builder()
                .name("Груша Конференция")
                .category(ProductCategory.PEAR)
                .build());

        ProductType pear2 = productTypeRepository.save(ProductType.builder()
                .name("Груша Вильямс")
                .category(ProductCategory.PEAR)
                .build());

        ProductType apple1 = productTypeRepository.save(ProductType.builder()
                .name("Яблоко Антоновка")
                .category(ProductCategory.APPLE)
                .build());

        ProductType apple2 = productTypeRepository.save(ProductType.builder()
                .name("Яблоко Голден")
                .category(ProductCategory.APPLE)
                .build());

        log.info("Создано {} видов продукции", 4);

        List<ProductType> products = List.of(pear1, pear2, apple1, apple2);
        List<Supplier> suppliers = List.of(supplier1, supplier2, supplier3);

        // Период действия цен
        LocalDate validFrom = LocalDate.of(2026, 1, 1);
        LocalDate validUntil = LocalDate.of(2026, 12, 31);

        // Базовые цены для каждого продукта
        BigDecimal[] basePrices = {
                new BigDecimal("150.00"), // Груша Конференция
                new BigDecimal("130.00"), // Груша Вильямс
                new BigDecimal("80.00"), // Яблоко Антоновка
                new BigDecimal("120.00") // Яблоко Голден
        };

        // Коэффициенты для разных поставщиков
        BigDecimal[] supplierCoefficients = {
                new BigDecimal("1.00"), // Фруктовый мир - базовые цены
                new BigDecimal("0.95"), // АгроПоставка - на 5% дешевле
                new BigDecimal("1.05") // ЮгФрукт - на 5% дороже
        };

        int priceCount = 0;
        for (int s = 0; s < suppliers.size(); s++) {
            for (int p = 0; p < products.size(); p++) {
                BigDecimal price = basePrices[p].multiply(supplierCoefficients[s])
                        .setScale(2, java.math.RoundingMode.HALF_UP);

                supplierPriceRepository.save(SupplierPrice.builder()
                        .supplier(suppliers.get(s))
                        .productType(products.get(p))
                        .pricePerKg(price)
                        .validFrom(validFrom)
                        .validUntil(validUntil)
                        .build());
                priceCount++;
            }
        }

        log.info("Создано {} цен поставщиков", priceCount);
        log.info("Инициализация завершена успешно!");
    }
}

package org.example.nord.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;
import org.example.nord.entity.ProductCategory;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProductTypeDto {

    private Long id;

    @NotBlank(message = "Название продукта обязательно")
    @Size(max = 255, message = "Название не должно превышать 255 символов")
    private String name;

    @NotNull(message = "Категория обязательна")
    private ProductCategory category;
}

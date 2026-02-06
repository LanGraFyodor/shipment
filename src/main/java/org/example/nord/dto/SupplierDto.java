package org.example.nord.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SupplierDto {

    private Long id;

    @NotBlank(message = "Название поставщика обязательно")
    @Size(max = 255, message = "Название не должно превышать 255 символов")
    private String name;

    @Size(max = 500, message = "Контактная информация не должна превышать 500 символов")
    private String contactInfo;
}

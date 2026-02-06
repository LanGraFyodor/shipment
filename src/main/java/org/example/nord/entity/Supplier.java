package org.example.nord.entity;

import jakarta.persistence.*;
import lombok.*;

/**
 * Поставщик
 */
@Entity
@Table(name = "suppliers")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Supplier {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 255)
    private String name;

    @Column(name = "contact_info", length = 500)
    private String contactInfo;
}

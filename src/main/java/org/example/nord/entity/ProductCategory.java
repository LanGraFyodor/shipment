package org.example.nord.entity;

/**
 * Категория продукции
 */
public enum ProductCategory {
    PEAR("Груша"),
    APPLE("Яблоко");

    private final String displayName;

    ProductCategory(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}

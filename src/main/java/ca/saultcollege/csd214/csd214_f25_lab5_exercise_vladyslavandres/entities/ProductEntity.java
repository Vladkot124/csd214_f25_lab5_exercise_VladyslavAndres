package ca.saultcollege.csd214.csd214_f25_lab5_exercise_vladyslavandres.entities;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "products")
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(
        name = "dtype",
        discriminatorType = DiscriminatorType.STRING,
        length = 31
)
public abstract class ProductEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(precision = 10, scale = 2, nullable = false)
    private BigDecimal price;

    @Column(name = "product_type", nullable = false, length = 31)
    private String productType;

    // ✅ THIS fixes your current crash
    @Column(name = "quantity_in_stock", nullable = false)
    private Integer quantityInStock = 0;

    protected ProductEntity() {}

    @PrePersist
    @PreUpdate
    private void ensureDefaults() {
        if (productType == null || productType.isBlank()) {
            // BookEntity -> BOOK   (also handles ProductEntity -> PRODUCT)
            String simple = getClass().getSimpleName();
            simple = simple.replace("Entity", "");
            productType = simple.toUpperCase();
        }
        if (quantityInStock == null) {
            quantityInStock = 0;
        }
        if (price == null) {
            price = BigDecimal.ZERO;
        }
        if (name != null) {
            name = name.trim();
        }
    }

    public Long getId() { return id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }

    public String getProductType() { return productType; }
    public void setProductType(String productType) { this.productType = productType; }

    public Integer getQuantityInStock() { return quantityInStock; }
    public void setQuantityInStock(Integer quantityInStock) { this.quantityInStock = quantityInStock; }
}

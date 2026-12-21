package com.example.demo.entity;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;

@Entity
@Table(name = "products")
public class Product {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank private String title;
    @ManyToOne(optional=false) @JoinColumn(name="category_id", nullable=false) private Category category;
    @ManyToOne(optional=false) @JoinColumn(name="manufacturer_id", nullable=false) private Manufacturer manufacturer;
    @NotNull @DecimalMin("0.01") @Column(precision=10, scale=2) private BigDecimal price;
    @NotNull @Min(0) private Integer stock;
    @NotNull @DecimalMin("0.1") private Double height;
    @Column(length=2000) private String description;
    @Column(name="image_path", length=500) private String imagePath;
    public Long getId(){return id;}
    public String getTitle(){return title;} public void setTitle(String v){title=v;}
    public Category getCategory(){return category;} public void setCategory(Category v){category=v;}
    public Manufacturer getManufacturer(){return manufacturer;} public void setManufacturer(Manufacturer v){manufacturer=v;}
    public BigDecimal getPrice(){return price;} public void setPrice(BigDecimal v){price=v;}
    public Integer getStock(){return stock;} public void setStock(Integer v){stock=v;}
    public Double getHeight(){return height;} public void setHeight(Double v){height=v;}
    public String getDescription(){return description;} public void setDescription(String v){description=v;}
    public String getImagePath(){return imagePath;} public void setImagePath(String v){imagePath=v;}
}

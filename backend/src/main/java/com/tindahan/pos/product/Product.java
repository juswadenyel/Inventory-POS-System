package com.tindahan.pos.product;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;

@Entity @Table(name = "products", uniqueConstraints = @UniqueConstraint(columnNames = "barcode"))
public class Product {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
  @NotBlank private String name;
  @NotBlank private String barcode;
  @NotNull @DecimalMin("0.00") private BigDecimal price;
  @NotNull @Min(0) private Integer stock = 0;
  @NotNull @Min(0) private Integer lowStockThreshold = 5;
  private String category;
  public Long getId(){return id;} public String getName(){return name;} public void setName(String v){name=v;}
  public String getBarcode(){return barcode;} public void setBarcode(String v){barcode=v;}
  public BigDecimal getPrice(){return price;} public void setPrice(BigDecimal v){price=v;}
  public Integer getStock(){return stock;} public void setStock(Integer v){stock=v;}
  public Integer getLowStockThreshold(){return lowStockThreshold;} public void setLowStockThreshold(Integer v){lowStockThreshold=v;}
  public String getCategory(){return category;} public void setCategory(String v){category=v;}
}

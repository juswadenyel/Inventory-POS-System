package com.tindahan.pos.sale;
import jakarta.persistence.*; import java.math.BigDecimal;
@Entity @Table(name="sale_items") public class SaleItem {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id; private Long productId; private String productName; private Integer quantity; private BigDecimal unitPrice;
 public Long getProductId(){return productId;} public void setProductId(Long v){productId=v;} public String getProductName(){return productName;} public void setProductName(String v){productName=v;} public Integer getQuantity(){return quantity;} public void setQuantity(Integer v){quantity=v;} public BigDecimal getUnitPrice(){return unitPrice;} public void setUnitPrice(BigDecimal v){unitPrice=v;}
}

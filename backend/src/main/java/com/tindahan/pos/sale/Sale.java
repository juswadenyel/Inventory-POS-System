package com.tindahan.pos.sale;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.*;
@Entity @Table(name="sales") public class Sale {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 private Instant createdAt = Instant.now(); private BigDecimal total;
 @OneToMany(cascade=CascadeType.ALL) @JoinColumn(name="sale_id") private List<SaleItem> items = new ArrayList<>();
 public Long getId(){return id;} public Instant getCreatedAt(){return createdAt;} public BigDecimal getTotal(){return total;} public void setTotal(BigDecimal v){total=v;} public List<SaleItem> getItems(){return items;} public void setItems(List<SaleItem> v){items=v;}
}

package com.tindahan.pos.product;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;
public interface ProductRepository extends JpaRepository<Product, Long> {
  Optional<Product> findByBarcode(String barcode);
  List<Product> findByStockLessThanEqual(Integer stock);
}

package com.tindahan.pos.api;

import com.tindahan.pos.product.*;
import com.tindahan.pos.sale.*;
import jakarta.validation.Valid;
import org.springframework.http.*;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;
import java.time.*;
import java.util.*;
import java.util.stream.Collectors;

@RestController @RequestMapping("/api")
public class PosController {
  private final ProductRepository products; private final SaleRepository sales;
  public PosController(ProductRepository products, SaleRepository sales){this.products=products;this.sales=sales;}

  @GetMapping("/products") public List<Product> products(){return products.findAll();}
  @GetMapping("/products/barcode/{code}") public Product byBarcode(@PathVariable String code){return products.findByBarcode(code).orElseThrow(()->new NoSuchElementException("Barcode not found"));}
  @PostMapping("/products") @ResponseStatus(HttpStatus.CREATED) public Product create(@Valid @RequestBody Product product){return products.save(product);}
  @PutMapping("/products/{id}") public Product update(@PathVariable Long id,@Valid @RequestBody Product body){
    Product p=products.findById(id).orElseThrow(); p.setName(body.getName());p.setBarcode(body.getBarcode());p.setPrice(body.getPrice());p.setStock(body.getStock());p.setLowStockThreshold(body.getLowStockThreshold());p.setCategory(body.getCategory()); return products.save(p);
  }
  @GetMapping("/alerts/low-stock") public List<Product> lowStock(){return products.findAll().stream().filter(p->p.getStock()<=p.getLowStockThreshold()).toList();}

  record CartLine(Long productId, Integer quantity) {} record CheckoutRequest(List<CartLine> items) {}
  @PostMapping("/sales") @Transactional public Sale checkout(@RequestBody CheckoutRequest request){
    if(request.items()==null || request.items().isEmpty()) throw new IllegalArgumentException("Cart cannot be empty");
    Sale sale=new Sale(); List<SaleItem> lines=new ArrayList<>(); BigDecimal total=BigDecimal.ZERO;
    for(CartLine line:request.items()) { Product p=products.findById(line.productId()).orElseThrow();
      if(line.quantity()==null || line.quantity()<1 || p.getStock()<line.quantity()) throw new IllegalArgumentException("Insufficient stock for "+p.getName());
      p.setStock(p.getStock()-line.quantity()); products.save(p); SaleItem item=new SaleItem(); item.setProductId(p.getId());item.setProductName(p.getName());item.setQuantity(line.quantity());item.setUnitPrice(p.getPrice());lines.add(item); total=total.add(p.getPrice().multiply(BigDecimal.valueOf(line.quantity())));
    } sale.setItems(lines);sale.setTotal(total);return sales.save(sale);
  }
  @GetMapping("/analytics") public Map<String,Object> analytics(){
    List<Sale> all=sales.findAll(); Instant start=LocalDate.now().minusDays(6).atStartOfDay(ZoneId.systemDefault()).toInstant();
    Map<String,BigDecimal> daily=new LinkedHashMap<>(); for(int i=6;i>=0;i--) daily.put(LocalDate.now().minusDays(i).toString(),BigDecimal.ZERO);
    Map<String,Integer> top=new HashMap<>(); BigDecimal week=BigDecimal.ZERO;
    for(Sale sale:all){ if(sale.getCreatedAt().isBefore(start)) continue; String d=sale.getCreatedAt().atZone(ZoneId.systemDefault()).toLocalDate().toString(); daily.computeIfPresent(d,(k,v)->v.add(sale.getTotal())); week=week.add(sale.getTotal()); for(SaleItem item:sale.getItems())top.merge(item.getProductName(),item.getQuantity(),Integer::sum); }
    List<Map<String,Object>> best=top.entrySet().stream().sorted(Map.Entry.<String,Integer>comparingByValue().reversed()).limit(5).map(e->Map.<String,Object>of("name",e.getKey(),"quantity",e.getValue())).toList();
    return Map.of("weeklyRevenue",week,"orders",all.stream().filter(s->!s.getCreatedAt().isBefore(start)).count(),"dailyRevenue",daily,"topProducts",best);
  }
  @ExceptionHandler({NoSuchElementException.class,IllegalArgumentException.class}) ResponseEntity<Map<String,String>> bad(RuntimeException e){return ResponseEntity.badRequest().body(Map.of("message",e.getMessage()));}
}

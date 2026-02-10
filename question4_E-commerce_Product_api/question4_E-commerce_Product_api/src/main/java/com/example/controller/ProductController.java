package com.example.controller;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.model.Product;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    List<Product> products=new ArrayList<>(Arrays.asList(
            new Product(1L,"Laptop","Gaming laptop",1200.0,"Electronics",5,"Dell"),
            new Product(2L,"Phone","Smartphone",800.0,"Electronics",10,"Samsung"),
            new Product(3L,"Shoes","Running shoes",100.0,"Fashion",20,"Nike")
    ));

    @GetMapping
    public List<Product> all(@RequestParam(required=false) Integer page,
                             @RequestParam(required=false) Integer limit){
        if(page==null||limit==null) return products;
        int start=page*limit;
        int end=Math.min(start+limit,products.size());
        return products.subList(start,end);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Product> byId(@PathVariable Long id){
        return products.stream().filter(p->p.getProductId().equals(id))
                .findFirst().map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/category/{cat}")
    public List<Product> byCategory(@PathVariable String cat){
        return products.stream()
                .filter(p->p.getCategory().equalsIgnoreCase(cat)).toList();
    }

    @GetMapping("/brand/{brand}")
    public List<Product> byBrand(@PathVariable String brand){
        return products.stream()
                .filter(p->p.getBrand().equalsIgnoreCase(brand)).toList();
    }

    @GetMapping("/search")
    public List<Product> search(@RequestParam String keyword){
        return products.stream()
                .filter(p->p.getName().toLowerCase().contains(keyword.toLowerCase())
                        ||p.getDescription().toLowerCase().contains(keyword.toLowerCase()))
                .toList();
    }

    @GetMapping("/price-range")
    public List<Product> range(@RequestParam double min,@RequestParam double max){
        return products.stream()
                .filter(p->p.getPrice()>=min && p.getPrice()<=max).toList();
    }

    @GetMapping("/in-stock")
    public List<Product> inStock(){
        return products.stream().filter(p->p.getStockQuantity()>0).toList();
    }

    @PostMapping
    public ResponseEntity<Product> add(@RequestBody Product p){
        p.setProductId((long)(products.size()+1));
        products.add(p);
        return ResponseEntity.status(201).body(p);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Product> update(@PathVariable Long id,@RequestBody Product u){
        for(Product p:products){
            if(p.getProductId().equals(id)){
                p.setName(u.getName());
                p.setDescription(u.getDescription());
                p.setPrice(u.getPrice());
                p.setCategory(u.getCategory());
                p.setStockQuantity(u.getStockQuantity());
                p.setBrand(u.getBrand());
                return ResponseEntity.ok(p);
            }
        }
        return ResponseEntity.notFound().build();
    }

    @PatchMapping("/{id}/stock")
    public ResponseEntity<Product> stock(@PathVariable Long id,
                                         @RequestParam int quantity){
        for(Product p:products){
            if(p.getProductId().equals(id)){
                p.setStockQuantity(quantity);
                return ResponseEntity.ok(p);
            }
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        boolean removed=products.removeIf(p->p.getProductId().equals(id));
        return removed?ResponseEntity.noContent().build():
                ResponseEntity.notFound().build();
    }
}
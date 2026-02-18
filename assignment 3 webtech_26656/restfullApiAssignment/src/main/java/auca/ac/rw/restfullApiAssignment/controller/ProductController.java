
package auca.ac.rw.restfullApiAssignment.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import auca.ac.rw.restfullApiAssignment.modal.ecommerce.Product;
import auca.ac.rw.restfullApiAssignment.service.ProductService;

@RestController
@RequestMapping("/api/products")    
public class ProductController {

    @Autowired
    private ProductService productService;

    // Search products by category
    @org.springframework.web.bind.annotation.GetMapping("/category/{category}")
    public ResponseEntity<?> getProductsByCategory(@org.springframework.web.bind.annotation.PathVariable String category) {
        return new ResponseEntity<>(productService.getProductsByCategory(category), HttpStatus.OK);
    }
    @PostMapping(value = "/addProduct", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> addNewProduct(@RequestBody Product product) {
        String saveProduct = productService.addNewProduct(product);

        if(saveProduct.equals("Product added successfully")){
            return new ResponseEntity<>(saveProduct, HttpStatus.OK);
        }else{
            return new ResponseEntity<>(saveProduct, HttpStatus.CONFLICT);
        }
    }
    // Get product by ID
    @org.springframework.web.bind.annotation.GetMapping("/{id}")
    public ResponseEntity<Object> getProductById(@org.springframework.web.bind.annotation.PathVariable Long id) {
        return productService.getProductById(id)
                .<ResponseEntity<Object>>map(product -> new ResponseEntity<>(product, HttpStatus.OK))
                .orElseGet(() -> new ResponseEntity<>("Product not found", HttpStatus.NOT_FOUND));
    }

    // Get all products
    @org.springframework.web.bind.annotation.GetMapping("/all")
    public ResponseEntity<?> getAllProducts() {
        return new ResponseEntity<>(productService.getAllProducts(), HttpStatus.OK);
    }

    // Update product
    @org.springframework.web.bind.annotation.PutMapping("/{id}")
    public ResponseEntity<?> updateProduct(@org.springframework.web.bind.annotation.PathVariable Long id, @RequestBody Product product) {
        String result = productService.updateProduct(id, product);
        if (result.equals("Product updated successfully")) {
            return new ResponseEntity<>(result, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(result, HttpStatus.NOT_FOUND);
        }
    }

    // Delete product
    @org.springframework.web.bind.annotation.DeleteMapping("/{id}")
    public ResponseEntity<?> deleteProduct(@org.springframework.web.bind.annotation.PathVariable Long id) {
        String result = productService.deleteProduct(id);
        if (result.equals("Product deleted successfully")) {
            return new ResponseEntity<>(result, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(result, HttpStatus.NOT_FOUND);
        }
    }
        // Search products by price
    @org.springframework.web.bind.annotation.GetMapping("/price/{price}")
    public ResponseEntity<?> getProductsByPrice(@org.springframework.web.bind.annotation.PathVariable Double price) {
        return new ResponseEntity<>(productService.getProductsByPrice(price), HttpStatus.OK);
    }

    // Search products by brand
    @org.springframework.web.bind.annotation.GetMapping("/brand/{brand}")
    public ResponseEntity<?> getProductsByBrand(@org.springframework.web.bind.annotation.PathVariable String brand) {
        return new ResponseEntity<>(productService.getProductsByBrand(brand), HttpStatus.OK);
    }
}

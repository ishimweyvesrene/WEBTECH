package auca.ac.rw.restfullApiAssignment.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import auca.ac.rw.restfullApiAssignment.modal.ecommerce.Product;




@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
	java.util.List<Product> findByCategory(String category);
	java.util.List<Product> findByPrice(Double price);
	java.util.List<Product> findByBrand(String brand);
}

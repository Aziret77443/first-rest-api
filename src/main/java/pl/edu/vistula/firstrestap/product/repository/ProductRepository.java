package pl.edu.vistula.firstrestap.product.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pl.edu.vistula.firstrestap.product.domain.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {
}
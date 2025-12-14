package sv.edu.ufg.backendCS103014.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import sv.edu.ufg.backendCS103014.model.Products;

public interface ProductsRepository extends JpaRepository<Products, Integer> {
}

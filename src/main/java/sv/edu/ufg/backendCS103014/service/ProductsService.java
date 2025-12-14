package sv.edu.ufg.backendCS103014.service;

import sv.edu.ufg.backendCS103014.model.Products;
import java.util.List;

public interface ProductsService {
    List<Products> getAllProducts();
    Products getProductById(Integer id);
    Products saveProduct(Products product);
    void deleteProduct(Integer id);
}

package sv.edu.ufg.backendCS103014.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import sv.edu.ufg.backendCS103014.model.Products;
import sv.edu.ufg.backendCS103014.service.ProductsService;

import java.util.List;

@RestController
@RequestMapping("/api/products")
@CrossOrigin
public class ProductsController {
    @Autowired
    private ProductsService productsService;

    @GetMapping
    public List<Products> getAllProducts(){
        return productsService.getAllProducts();
    }

    @GetMapping("/{id}")
    public Products getProductById(@PathVariable Integer id) {
        return  productsService.getProductById(id);
    }

    @PostMapping
    public Products createProduct(@RequestBody Products product){
        return productsService.saveProduct(product);
    }

    @PutMapping("/{id}")
    public Products updateProduct(@PathVariable Integer id, @RequestBody Products product){
        product.setId(id);
        return productsService.saveProduct(product);
    }

    @DeleteMapping("/{id}")
    public void deleteProduct(@PathVariable Integer id) {
        productsService.deleteProduct(id);
    }
}

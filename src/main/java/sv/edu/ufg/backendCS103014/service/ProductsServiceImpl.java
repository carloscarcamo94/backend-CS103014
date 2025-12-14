package sv.edu.ufg.backendCS103014.service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import sv.edu.ufg.backendCS103014.model.Products;
import sv.edu.ufg.backendCS103014.repository.ProductsRepository;

import java.util.List;
import java.util.Optional;

@Service
public class ProductsServiceImpl implements ProductsService {
    @Autowired
    private ProductsRepository productsRepository;

    @Override
    public List<Products> getAllProducts() {
        return productsRepository.findAll();
    }

    @Override
    public Products getProductById(Integer id){
        Optional<Products> productsOptional = productsRepository.findById(id);
        return productsOptional.orElse(null);
    }

    @Override
    public Products saveProduct(Products product){
        return productsRepository.save(product);
    }

    @Override
    public void deleteProduct(Integer id){
        productsRepository.deleteById(id);
    }
}

package com.springproject1.base.repositories;

import com.springproject1.base.models.Product;

import java.util.Arrays;
import java.util.List;

public class ProductRepository {
    private List<Product> data;

    public ProductRepository() {
        this.data = Arrays.asList(
                new Product(1L, "Memoria corsair 32", 30L),
                new Product(2L, "CPU intel Core i9", 850L),
                new Product(3L, "Teclado razer", 18L),
                new Product(4L, "Motherboard", 490L)
        );
    }
    public List<Product> findAll(){
        return this.data;
    }
    public Product findById(Long id){
        return data.stream().filter(p -> p.getId().equals(id)).findFirst().orElse(null);
    }


}

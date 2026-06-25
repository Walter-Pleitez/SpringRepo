package com.springproject1.base.controllers;

import com.springproject1.base.models.Product;
import com.springproject1.base.services.ProductService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api1")
public class Controller1 {
    private ProductService service = new ProductService();

    @GetMapping
    public List<Product> List(){
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Product show(@PathVariable Long id){
        ProductService service = new ProductService();
        return service.findById(id);
    }


}

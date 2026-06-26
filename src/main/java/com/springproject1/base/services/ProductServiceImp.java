package com.springproject1.base.services;

import com.springproject1.base.models.Product;
import com.springproject1.base.repositories.ProductRepositoryImp;

import java.util.List;
import java.util.stream.Collectors;

//MANEJA LAS TRANSACTIONS LOS REPOSITOREIS DEBEN TENER LOS CONTROLLERS LO MAS SIMPLE POSIBLE
public class ProductServiceImp implements ProductService{
    private ProductRepositoryImp repository = new ProductRepositoryImp();

    public List<Product> findAll(){
        return repository.findAll().stream().map(p -> {
            Double priceTax = p.getPrice() * 1.25d;
            //Product newProd = new Product(p.getId(), p.getName(), priceTax.longValue());

            //clone() envia un Object por eso se hace el cast a Product
            Product newProd = (Product) p.clone();
            newProd.setPrice(priceTax.longValue());

            return newProd;
        }).collect(Collectors.toList());
    }
    public Product findById(Long id){
        return repository.findById(id);
    }

}

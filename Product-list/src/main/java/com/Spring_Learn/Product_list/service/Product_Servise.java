package com.Spring_Learn.Product_list.service;

import com.Spring_Learn.Product_list.Entity.ProductEntity;
import com.Spring_Learn.Product_list.Reposetory.Product_Rep;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class Product_Servise {
@Autowired
    private Product_Rep product;

public void saveEntry (ProductEntity productEntity)
{
product .save(productEntity);
}

public List<ProductEntity>  getAll(){
    return  product.findAll();
}
public Optional<ProductEntity> findById(ObjectId id){
    return  product.findById(id);
}
public void Delete(ObjectId id){
    product.deleteById(id);
}

}

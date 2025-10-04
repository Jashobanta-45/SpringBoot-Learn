package com.Spring_Learn.Product_list.Reposetory;

import com.Spring_Learn.Product_list.Entity.ProductEntity;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface Product_Rep extends MongoRepository<ProductEntity , ObjectId>{
}

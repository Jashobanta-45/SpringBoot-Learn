package com.Spring_Learn.Product_list.Entity;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.core.mapping.Document;
import java.time.LocalDateTime;




@Document(collection = "productEntity")
@Data
public class ProductEntity {
    private String name;
    private double Price;
    private String des;
    private LocalDateTime date;
    private ObjectId id;



}
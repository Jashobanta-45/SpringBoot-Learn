package com.Spring_Learn.Product_list.Controller;

import com.Spring_Learn.Product_list.Entity.ProductEntity;
import com.Spring_Learn.Product_list.service.Product_Servise;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/product")
public class ProductController {

    @Autowired
    private Product_Servise productservice;


@GetMapping
public List<ProductEntity> getAllp(){
    return  productservice.getAll();
}
@PostMapping
public ResponseEntity<ProductEntity> createEntry(@RequestBody  ProductEntity product){
    try {
        product.setDate(LocalDateTime.now());
        productservice.saveEntry(product);
        return new ResponseEntity<>(product, HttpStatus.CREATED);

    } catch (Exception e) {
        return new ResponseEntity<>(product, HttpStatus.BAD_REQUEST);
    }
}
@GetMapping("id/{myid}")
public ResponseEntity<ProductEntity> getById(@PathVariable ObjectId myid) {
    Optional<ProductEntity> productEntityOpt = productservice.findById(myid);
    if (productEntityOpt.isPresent()) {
        return new ResponseEntity<>(productEntityOpt.get(), HttpStatus.OK);
    } else {
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
}
@DeleteMapping("id/{myid}")
public  ResponseEntity<Object> deletbyid(@PathVariable ObjectId myid){
         productservice.Delete(myid);
    return new ResponseEntity<>(HttpStatus.NOT_FOUND);
}
@PutMapping("id/{myid}")
    public  ResponseEntity<Object> updateid(@PathVariable ObjectId myid , @RequestBody  ProductEntity newproduct){
    ProductEntity oldproduct = productservice.findById(myid).orElse(null);
if (oldproduct != null){
    oldproduct.setName(newproduct.getName() != null && !newproduct.getName().equals(" ") ? newproduct.getName() : oldproduct.getName());
    oldproduct.setPrice( newproduct.getPrice() != 0.0  ? newproduct.getPrice(): oldproduct.getPrice());
    oldproduct.setDes(newproduct.getDes() != null && !newproduct.getDes().equals(" ") ? newproduct.getDes() : oldproduct.getDes());
    productservice.saveEntry(oldproduct);
    return new ResponseEntity<>(HttpStatus.OK);
}
    return  new ResponseEntity<>(HttpStatus.NOT_FOUND);
}


}

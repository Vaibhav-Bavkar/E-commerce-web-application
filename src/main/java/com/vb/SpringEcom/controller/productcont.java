package com.vb.SpringEcom.controller;

import com.vb.SpringEcom.Service.productservice;
import com.vb.SpringEcom.model.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.sql.SQLOutput;
import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin
public class productcont {
    @Autowired
    private productservice ser;


    //Get all products
    @GetMapping("/products")
    public List<Product> product(){
        return ser.getallproducts();
    }

    //Fetch product by ID
    @GetMapping("/product/{id}")
    public ResponseEntity<Product> getproductbyID(@PathVariable int id){
        Product product =ser.getproductbyID(id);

        if(product.getId() > 0)
            return new ResponseEntity<>(product,HttpStatus.OK);
        else
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    //Add new product to DB or server
    @PostMapping("/product")
    public ResponseEntity<?> addproduct(@RequestPart Product product, @RequestPart MultipartFile imageFile){
        Product proo = null;
        try {
            proo = ser.addorupdateproduct(product,imageFile);
            return new ResponseEntity<>(proo,HttpStatus.CREATED);
        } catch (IOException e) {
            return new ResponseEntity<>(e.getMessage(),HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    //fetch image to each product
    @GetMapping("/product/{productid}/image")
    public ResponseEntity<byte[]> getproductbyid(@PathVariable int productid){
        Product prod =ser.getproductbyID(productid);
        if(prod.getId() > 0)
            return new ResponseEntity<>(prod.getImageData(),HttpStatus.OK);
        else
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
    //to update the details
    @PutMapping("/product/{id}")
    public ResponseEntity<String> updateproduct(@PathVariable int id, @RequestPart Product product, @RequestPart MultipartFile imageFile) {
        Product updated = null;
        try{
            updated = ser.addorupdateproduct(product,imageFile);
            return new  ResponseEntity<>("Updated",HttpStatus.OK);
        }catch(IOException e){
            return new ResponseEntity<>(e.getMessage(),HttpStatus.NOT_FOUND);
        }
    }
    //To delete the product
    @DeleteMapping("/product/{id}")
    public ResponseEntity<String> deleteprod(@PathVariable int id){
       Product prod =ser.getproductbyID(id);
       if(prod != null) {
           ser.deleteproduct(id);
           return new ResponseEntity<>("Deleted" , HttpStatus.OK);
       }else{
           return new ResponseEntity<>(HttpStatus.NOT_FOUND);
       }
    }


    @GetMapping("/product/search")
    public ResponseEntity<List<Product>> searchproducts(@RequestParam String keyword ){
        List<Product> prods = ser.searchproducts(keyword);
        System.out.println("Searching with" + keyword);
        return new ResponseEntity<>(prods,HttpStatus.OK);
    }

}

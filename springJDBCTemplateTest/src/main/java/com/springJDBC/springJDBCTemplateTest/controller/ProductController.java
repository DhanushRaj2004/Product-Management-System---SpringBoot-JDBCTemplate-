package com.springJDBC.springJDBCTemplateTest.controller;

import com.springJDBC.springJDBCTemplateTest.exception.ProductIDNotFoundException;
import com.springJDBC.springJDBCTemplateTest.model.Product;
import com.springJDBC.springJDBCTemplateTest.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/product")
public class ProductController {

    @Autowired
    ProductService productService;

    @PostMapping("/add")
    public String addProduct(@RequestBody Product product){
        return productService.addProduct(product);
    }

    @GetMapping("/getAll")
    public List<Product> getAllProduct(){
        return productService.getAllProduct();
    }

    @GetMapping("/get/{id}")
    public List<Product> getProductById(@PathVariable("id") int id){
        return productService.getProductById(id);
    }

    @PutMapping("/update/{id}")
    public String updateProductById(@RequestBody Product product,@PathVariable("id") int id){
        return productService.updateProductById(product,id);
    }


    @DeleteMapping("/delete/{id}")
    public String delById(@PathVariable("id") int id){
        return productService.delById(id);
    }

    @ExceptionHandler(ProductIDNotFoundException.class)
    public Map<String,String> idNotFoundHandler(ProductIDNotFoundException productIDNotFoundException){
        Map<String,String> msg = new HashMap<>();

        msg.put("message",productIDNotFoundException.getMsg());

        return msg;
    }

}

package com.springJDBC.springJDBCTemplateTest.service;

import com.springJDBC.springJDBCTemplateTest.exception.ProductIDNotFoundException;
import com.springJDBC.springJDBCTemplateTest.model.Product;
import com.springJDBC.springJDBCTemplateTest.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class ProductService {

    @Autowired
    ProductRepository productRepository;



    public String addProduct(Product product) {
        return productRepository.addProduct(product);
    }

    public List<Product> getAllProduct() {
        return productRepository.findAll();
    }

    public List<Product> getProductById(int id) {
        List<Product> products = productRepository.findById(id);
        if(products.isEmpty()){
            throw new ProductIDNotFoundException("ID Not found");
        }
        return products;
    }


    public String delById(int id) {
        int res = productRepository.deleteById(id);
        if(res == 0){
            throw new ProductIDNotFoundException("ID Not Found");
        }

        return "Product with ID - " + id +" deleted successfully";
    }

    public String updateProductById(Product product, int id) {
        List<Product> products = getProductById(id);

        if(products.isEmpty()){
            throw new ProductIDNotFoundException("ID Not Found");
        }

//        System.out.println(products);
//        System.out.println(products.get(0).getName());
//        System.out.println(products.get(0).getCategory());
//        System.out.println(products.get(0).getStatus());
//        System.out.println(product.toString());

        if(product.getName() == null){
            product.setName(products.get(0).getName());
        }
        if(product.getCategory() == null){
            product.setCategory(products.get(0).getCategory());
        }

        if(product.getStatus() == null){
            product.setStatus(products.get(0).getStatus());
        }

        if(product.getQuantity() == 0){
            System.out.println("Inside Quant changes");
            product.setQuantity(products.get(0).getQuantity());
        }

        if(product.getPrice() == 0.0){
            product.setPrice(products.get(0).getPrice());
        }

        productRepository.updateById(product,id);
        return "Product with ID - " + id + " updated successfully";
    }

}

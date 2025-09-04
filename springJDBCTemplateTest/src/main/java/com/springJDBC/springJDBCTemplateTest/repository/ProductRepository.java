package com.springJDBC.springJDBCTemplateTest.repository;

import com.springJDBC.springJDBCTemplateTest.model.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class ProductRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Autowired
    Product product;

    public JdbcTemplate getJdbcTemplate() {
        return jdbcTemplate;
    }

    public void setJdbcTemplate(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public String addProduct(Product product){

        String query = "INSERT INTO product_manage(name,category,status,quantity,price) VALUES(?,?,?,?,?)";

        int result = jdbcTemplate.update(query,product.getName(),product.getCategory(),product.getStatus(),product.getQuantity(),product.getPrice());

        return result + " product added successfully";

    }

    public List<Product> findAll(){
        String query = "SELECT * FROM product_manage";

        return jdbcTemplate.query(query,(rs,row) -> {
            Product p = new Product();
            p.setId(rs.getInt(1));
            p.setName(rs.getString(2));
            p.setCategory(rs.getString(3));
            p.setStatus(rs.getString(4));
            p.setQuantity(rs.getInt(5));
            p.setPrice(rs.getDouble(6));
            return p;
        });
    }

    public List<Product> findById(int id){
        String query = "SELECT * FROM product_manage WHERE id=?";

        return jdbcTemplate.query(query,(rs,row) -> {
            Product p = new Product();
            p.setId(rs.getInt(1));
            p.setName(rs.getString(2));
            p.setCategory(rs.getString(3));
            p.setStatus(rs.getString(4));
            p.setQuantity(rs.getInt(5));
            p.setPrice(rs.getDouble(6));
            return p;
        },id);
    }

    public int updateById(Product product,int id){
        String query = "UPDATE product_manage SET name=?,category=?,status=?,quantity=?,price=? WHERE id=?";

        return jdbcTemplate.update(query,product.getName(),product.getCategory(),product.getStatus(),product.getQuantity(),product.getPrice(),id);
    }

    public int deleteById(int id){
        String query = "DELETE FROM product_manage WHERE id=?";
        return jdbcTemplate.update(query,id);
    }



}

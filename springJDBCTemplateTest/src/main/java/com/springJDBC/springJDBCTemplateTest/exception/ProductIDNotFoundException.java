package com.springJDBC.springJDBCTemplateTest.exception;

import org.springframework.stereotype.Component;

@Component
public class ProductIDNotFoundException extends RuntimeException{

    private String msg;

    public ProductIDNotFoundException(String message) {
        msg = message;
    }

    public ProductIDNotFoundException(){};

    public String getMsg() {
        return msg;
    }


}

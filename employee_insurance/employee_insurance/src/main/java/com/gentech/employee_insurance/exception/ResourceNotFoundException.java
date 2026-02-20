package com.gentech.employee_insurance.exception;

public class ResourceNotFoundException extends RuntimeException{
    public ResourceNotFoundException(String s){
        super("Resource not found");
    }

}


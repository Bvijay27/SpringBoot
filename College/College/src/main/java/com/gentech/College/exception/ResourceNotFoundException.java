package com.gentech.College.exception;

public class ResourceNotFoundException extends RuntimeException{
public ResourceNotFoundException(String s)
{
super("Resource not found");
}
}

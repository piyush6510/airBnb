package com.codingshuttele.project.airBnbApp.exception;

public class ResourceNotFoundException extends  RuntimeException{
    public ResourceNotFoundException( String msg) {
        super(msg);
    }
}

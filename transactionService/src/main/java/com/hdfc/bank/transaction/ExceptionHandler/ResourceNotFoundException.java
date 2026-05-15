package com.hdfc.bank.transaction.ExceptionHandler;

public class ResourceNotFoundException extends RuntimeException {

    public ResourceNotFoundException (String s){
        super(s);
    }
    public ResourceNotFoundException(){
        super("Resourse not found !!");

    }

}

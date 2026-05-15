package com.hdfc.bank.user_service.ExceptionHandaler;
public class  ResourceNotFoundException extends RuntimeException {

    public ResourceNotFoundException (String s){
        super(s);}

    public ResourceNotFoundException(){
        super("Resource not found !!");
    }
}

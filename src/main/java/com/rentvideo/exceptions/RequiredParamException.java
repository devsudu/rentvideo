package com.rentvideo.exceptions;

public class RequiredParamException extends Exception {
    public RequiredParamException(String message){
        super(message);
    }
}
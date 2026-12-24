package com.rentvideo.exceptions;

public class VideoRentalNotFoundException extends Exception {
    public VideoRentalNotFoundException(String message){
        super(message);
    }
}
package com.rentvideo.exceptions;

public class VideoNotFoundException extends Exception {
    public VideoNotFoundException(String message){
        super(message);
    }
}
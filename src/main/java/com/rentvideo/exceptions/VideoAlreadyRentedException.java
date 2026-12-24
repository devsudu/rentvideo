package com.rentvideo.exceptions;

public class VideoAlreadyRentedException extends Exception {
    public VideoAlreadyRentedException(String message){
        super(message);
    }
}

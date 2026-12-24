package com.rentvideo.services;

import java.util.List;

import org.springframework.web.bind.annotation.RequestParam;

import com.rentvideo.dtos.CreateRentalDto;
import com.rentvideo.exceptions.InvalidRentalIdException;
import com.rentvideo.exceptions.RequiredParamException;
import com.rentvideo.exceptions.UserNotFoundException;
import com.rentvideo.exceptions.VideoAlreadyRentedException;
import com.rentvideo.exceptions.VideoNotFoundException;
import com.rentvideo.exceptions.VideoRentalNotFoundException;
import com.rentvideo.models.Rental;
import com.rentvideo.models.RentalHistory;

public interface RentalService {
    Rental getRentalById(Long rentalId) throws InvalidRentalIdException ;

    List<Rental> getRentalByUserId(Long userId) throws RequiredParamException;

    Rental createRental(CreateRentalDto createRentalDto) throws RequiredParamException, UserNotFoundException, VideoNotFoundException, VideoAlreadyRentedException;

    // Rental returnRental(CreateRentalDto createRentalDto) throws RequiredParamException, UserNotFoundException, VideoNotFoundException, VideoAlreadyRentedException;

    public Rental returnRental(@RequestParam("id") Long rentalId) throws RequiredParamException, UserNotFoundException, VideoNotFoundException, VideoAlreadyRentedException, VideoRentalNotFoundException;
}

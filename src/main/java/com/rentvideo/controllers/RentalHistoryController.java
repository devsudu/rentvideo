package com.rentvideo.controllers;

import com.rentvideo.dtos.RentalDto;
import com.rentvideo.dtos.RentalHistoryDto;
import com.rentvideo.exceptions.InvalidRentalIdException;
import com.rentvideo.exceptions.RequiredParamException;
import com.rentvideo.exceptions.VideoNotFoundException;
import com.rentvideo.exceptions.VideoRentalNotFoundException;
import com.rentvideo.exceptions.UserNotFoundException;
import com.rentvideo.exceptions.VideoAlreadyRentedException;
import com.rentvideo.models.Rental;
import com.rentvideo.models.RentalHistory;
import com.rentvideo.services.RentalHistoryService;
import com.rentvideo.services.RentalService;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/rental-history")
public class RentalHistoryController {
    private RentalHistoryService rentalHistoryService;

    public RentalHistoryController(RentalHistoryService rentalHistoryService){
          this.rentalHistoryService = rentalHistoryService;
    }

    @PostMapping
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public ResponseEntity<RentalHistoryDto> getRentalHistory(@RequestParam("id") Long userId) throws RequiredParamException, InvalidRentalIdException, UserNotFoundException, VideoNotFoundException, VideoAlreadyRentedException, VideoRentalNotFoundException{
        List<RentalHistory> fetchedRentalHistory = rentalHistoryService.getRentalHistory(userId);
        RentalHistoryDto rentalHistoryDto = new RentalHistoryDto();
        rentalHistoryDto.setRentalHistories(fetchedRentalHistory);
        return new ResponseEntity<RentalHistoryDto>(rentalHistoryDto, HttpStatus.OK);
    }
}

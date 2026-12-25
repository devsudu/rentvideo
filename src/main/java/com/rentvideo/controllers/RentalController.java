package com.rentvideo.controllers;

import com.rentvideo.dtos.VideoDto;
import com.rentvideo.dtos.UserDto;
import com.rentvideo.dtos.CreateRentalDto;
import com.rentvideo.dtos.GetVideoDto;
import com.rentvideo.dtos.RentalDto;
import com.rentvideo.exceptions.InvalidRentalIdException;
import com.rentvideo.exceptions.RequiredParamException;
import com.rentvideo.exceptions.VideoNotFoundException;
import com.rentvideo.exceptions.VideoRentalNotFoundException;
import com.rentvideo.exceptions.UserNotFoundException;
import com.rentvideo.exceptions.VideoAlreadyRentedException;
import com.rentvideo.models.Video;
import com.rentvideo.models.Rental;
import com.rentvideo.models.User;
import com.rentvideo.services.VideoService;
import com.rentvideo.services.RentalService;
import com.rentvideo.services.UserService;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/rental")
public class RentalController {
    @Autowired
    private RentalService rentalService;

    @PostMapping("/videos/{videoId}/rent")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public ResponseEntity<RentalDto> createRental(@RequestBody CreateRentalDto createRentalDto) throws RequiredParamException, InvalidRentalIdException, UserNotFoundException, VideoNotFoundException, VideoAlreadyRentedException{
        createRentalDto.validateCreateRentalDto();
        Rental newRental = rentalService.createRental(createRentalDto);
        RentalDto rentalDtoRes = RentalDto.from(newRental);
        return new ResponseEntity<RentalDto>(rentalDtoRes, HttpStatus.OK);
    }

    @GetMapping("/rentalId")
    @PreAuthorize("hasRole('ROLE_CUSTOMER')")
    public ResponseEntity<RentalDto> getRentalById(@RequestParam("id") Long rentalId) throws VideoNotFoundException, InvalidRentalIdException, UserNotFoundException{
        Rental rental = rentalService.getRentalById(rentalId);
        RentalDto rentalDto = RentalDto.from(rental);
        return new ResponseEntity<RentalDto>(rentalDto, HttpStatus.OK);
    }
    
    @GetMapping("/userId")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public ResponseEntity<List<RentalDto>> getRentalByUserId(@RequestParam("id") Long userId) throws VideoNotFoundException, InvalidRentalIdException, UserNotFoundException, RequiredParamException{
        List<Rental> rentalList = rentalService.getRentalByUserId(userId);
        List<RentalDto> rentalDtosList = rentalList.stream().map(rental -> {
            try {
                return RentalDto.from(rental);
            } catch (UserNotFoundException | InvalidRentalIdException e) {
                e.printStackTrace();
            }
            return null;
        }).collect(Collectors.toList());
        return new ResponseEntity<List<RentalDto>>(rentalDtosList, HttpStatus.OK);
    }

    // @PatchMapping("/id/{id}/title")
    // public ResponseEntity<VideoDto> updateTitleById(@PathVariable("id") Long videoId, @RequestParam("title") String title) throws RequiredParamException, UserNotFoundException, VideoNotFoundException{
    //     Video updatedVideo = videoService.updateTitleById(videoId, title);
    //     VideoDto videoDtoRes = VideoDto.from(updatedVideo);
    //     return new ResponseEntity<VideoDto>(videoDtoRes, HttpStatus.OK);
    // }

    // @PatchMapping("/id/{id}/director")
    // public ResponseEntity<VideoDto> updateDirectorById(@PathVariable("id") Long videoId, @RequestParam("director") String director) throws RequiredParamException, UserNotFoundException, VideoNotFoundException{
    //     Video updatedVideo = videoService.updateDirectorById(videoId, director);
    //     VideoDto videoDtoRes = VideoDto.from(updatedVideo);
    //     return new ResponseEntity<VideoDto>(videoDtoRes, HttpStatus.OK);
    // }

    @PatchMapping("/books/{rentalId}/return")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public ResponseEntity<RentalDto> returnRental(@PathVariable("rentalId") Long rentalId) throws RequiredParamException, InvalidRentalIdException, UserNotFoundException, VideoNotFoundException, VideoAlreadyRentedException, VideoRentalNotFoundException{
        Rental deletedRental = rentalService.returnRental(rentalId);
        RentalDto rentalDtoRes = RentalDto.from(deletedRental);
        return new ResponseEntity<RentalDto>(rentalDtoRes, HttpStatus.OK);
    }
}

package com.rentvideo.services.implementations;

import java.util.List;
import java.util.Optional;

import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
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
import com.rentvideo.models.User;
import com.rentvideo.models.Video;
import com.rentvideo.repositories.RentalHistoryRepository;
import com.rentvideo.repositories.RentalRepository;
import com.rentvideo.repositories.UserRepository;
import com.rentvideo.repositories.VideoRepository;
import com.rentvideo.services.RentalService;
import com.rentvideo.services.UserService;

@Service
public class RentalServiceImpl implements RentalService {
    private RentalRepository rentalRepository;
    private UserRepository userRepository;
    private VideoRepository videoRepository;
    private UserService userService;
    private RentalHistoryRepository rentalHistoryRepository;

    public RentalServiceImpl(RentalRepository rentalRepository, UserRepository userRepository, VideoRepository videoRepository, UserService userService, RentalHistoryRepository rentalHistoryRepository){
        this.rentalRepository = rentalRepository;
        this.userRepository = userRepository;
        this.videoRepository = videoRepository;
        this.userService = userService;
        this.rentalHistoryRepository = rentalHistoryRepository;
    }

    @Override
    public Rental getRentalById(Long rentalId) throws InvalidRentalIdException {
        if(rentalId <= 0){
            throw new InvalidRentalIdException("please pass valid rental id "+rentalId);
        }
        return this.rentalRepository.findById(rentalId).orElseThrow(() -> new InvalidRentalIdException("Rental not found for id "+rentalId));
    }

    @Override
    public List<Rental> getRentalByUserId(Long userId) throws RequiredParamException {
        if(userId <= 0){
            throw new RequiredParamException("please pass valid user id "+userId);
        }
        return this.rentalRepository.findAllByUser_UserId(userId);
    }

    @Override
    public Rental createRental(CreateRentalDto createRentalDto) throws RequiredParamException, UserNotFoundException, VideoNotFoundException, VideoAlreadyRentedException {
        Long uid = createRentalDto.getUserId();
        Long vid = createRentalDto.getVideoId();
        if(uid <= 0) throw new RequiredParamException("please pass valid user id");
        if(vid <= 0) throw new RequiredParamException("please pass valid video id ");

        if(rentalRepository.existsByUser_UserIdAndVideo_VideoId(uid, vid)) throw new VideoAlreadyRentedException("Video with id "+vid+" already rented");
        // List<Video> videos = videoRepository.findAllByUser_UserId(uid);
        List<Rental> rentals = rentalRepository.findAllByUser_UserId(uid);
        if(rentals.size() >= 2) throw new VideoAlreadyRentedException("Max 2 videos can be rented at a time");

        User fetchedUser = userRepository.findById(uid).orElseThrow(() -> new UserNotFoundException("User with id "+uid+ "does not exist"));
        Video fetchedVideo = videoRepository.findById(vid).orElseThrow(() -> new VideoNotFoundException("Video with id "+vid+ "does not exist"));

        Rental rentalToSave = Rental.builder()
                .setUser(fetchedUser)
                .setVideo(fetchedVideo)
                .build();
            
        return rentalRepository.save(rentalToSave);
    }

    // @Override
    // public Rental returnRental(CreateRentalDto createRentalDto) throws RequiredParamException, UserNotFoundException, VideoNotFoundException, VideoAlreadyRentedException {
    //     Long uid = createRentalDto.getUserId();
    //     Long vid = createRentalDto.getVideoId();
    //     if(uid <= 0) throw new RequiredParamException("please pass valid user id");
    //     if(vid <= 0) throw new RequiredParamException("please pass valid video id ");

    //     if(!rentalRepository.existsByUser_UserIdAndVideo_VideoId(uid, vid)) throw new VideoAlreadyRentedException("Video with id given does not exist");

    //     User fetchedUser = userRepository.findById(uid).orElseThrow(() -> new UserNotFoundException("User with id "+uid+ "does not exist"));
    //     Video fetchedVideo = videoRepository.findById(vid).orElseThrow(() -> new VideoNotFoundException("Video with id "+vid+ "does not exist"));

    //     RentalHistory rentalHistoryToSave = new RentalHistory();
    //     rentalHistoryToSave.setUser(fetchedUser);
    //     rentalHistoryToSave.setVideo(fetchedVideo);

    //     RentalHistory rentalHistory = rentalHistoryRepository.save(rentalHistoryToSave);
    //     rentalRepository.deleteAllById(null);
    // }

    @Override
    public Rental returnRental(@RequestParam("id") Long rentalId) throws RequiredParamException, UserNotFoundException, VideoNotFoundException, VideoAlreadyRentedException, VideoRentalNotFoundException {
        if(rentalId <= 0) throw new RequiredParamException("please pass valid rental id");

        Rental rental = rentalRepository.findById(rentalId).orElseThrow(() -> new VideoRentalNotFoundException("Rental with id "+rentalId+" does not exist"));

        RentalHistory rentalHistoryToSave = new RentalHistory();
        rentalHistoryToSave.setUser(rental.getUser());
        rentalHistoryToSave.setVideo(rental.getVideo());

        RentalHistory rentalHistory = rentalHistoryRepository.save(rentalHistoryToSave);
        rentalRepository.deleteById(rentalId);
        return rental;
    }
    
}

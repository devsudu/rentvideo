package com.rentvideo.dtos;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

import com.rentvideo.exceptions.UserNotFoundException;
import com.rentvideo.exceptions.InvalidRentalIdException;
import com.rentvideo.models.Rental;
import com.rentvideo.models.User;
import com.rentvideo.models.Video;

@Data
@NoArgsConstructor
public class RentalDto {
    private Long rentalId;
    private User user;
    private Video video;
    private Date createdAt;
    private Date updatedAt;

    private RentalDto(Rental rental) throws UserNotFoundException, InvalidRentalIdException{
        if(rental == null) throw new InvalidRentalIdException("Rental not found exception");
        this.rentalId = rental.getRentalId();
        this.user = rental.getUser();
        this.video = rental.getVideo();
        this.createdAt = user.getCreatedAt();
        this.updatedAt = user.getUpdatedAt();
    }

    public static RentalDto from(Rental rental) throws UserNotFoundException, InvalidRentalIdException{
        return new RentalDto(rental);
    }
}

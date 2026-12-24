package com.rentvideo.dtos;

import com.rentvideo.exceptions.InvalidRentalIdException;
import com.rentvideo.models.User;

import lombok.Data;

@Data
public class CreateRentalDto {
    private Long userId;
    private Long videoId;

    public boolean validateCreateRentalDto() throws InvalidRentalIdException{
        if(this.userId <= 0) throw new InvalidRentalIdException("Invalid userid");
        if(this.videoId <= 0) throw new InvalidRentalIdException("Invalid videoid");
        return true;
    }
}

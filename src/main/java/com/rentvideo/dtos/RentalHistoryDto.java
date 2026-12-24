package com.rentvideo.dtos;

import java.util.Date;
import java.util.List;

import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;

import com.rentvideo.models.RentalHistory;
import com.rentvideo.models.User;
import com.rentvideo.models.Video;

import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Data;

@Data
public class RentalHistoryDto {
    private List<RentalHistory> rentalHistories;
}

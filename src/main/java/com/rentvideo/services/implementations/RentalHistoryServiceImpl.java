package com.rentvideo.services.implementations;

import java.util.List;

import org.springframework.stereotype.Service;

import com.rentvideo.exceptions.RequiredParamException;
import com.rentvideo.models.RentalHistory;
import com.rentvideo.repositories.RentalHistoryRepository;
import com.rentvideo.services.RentalHistoryService;

@Service
public class RentalHistoryServiceImpl implements RentalHistoryService {

    private RentalHistoryRepository rentalHistoryRepository;

    public RentalHistoryServiceImpl(RentalHistoryRepository rentalHistoryRepository){
        this.rentalHistoryRepository = rentalHistoryRepository;
    }

    @Override
    public List<RentalHistory> getRentalHistory(Long userId) throws RequiredParamException {
        if(userId <= 0) throw new RequiredParamException("please pass valid userId id");
        
        List<RentalHistory> rentalHistories = rentalHistoryRepository.findAllByUser_UserId(userId);
        return  rentalHistories;
    }
    
}

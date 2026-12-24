package com.rentvideo.services;

import java.util.List;

import com.rentvideo.exceptions.RequiredParamException;
import com.rentvideo.models.RentalHistory;

public interface RentalHistoryService {
    List<RentalHistory> getRentalHistory(Long userId) throws RequiredParamException;
}

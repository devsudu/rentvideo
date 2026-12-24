package com.rentvideo.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.rentvideo.models.Rental;
import com.rentvideo.models.Video;

@Repository
public interface RentalRepository extends JpaRepository<Rental, Long> {
    // List<Rental> findAllByUserId(Long userId);
    List<Rental> findAllByUser_UserId(Long userId);
    boolean existsByUser_UserIdAndVideo_VideoId(Long userId, Long videoId);
}

package com.rentvideo.repositories;

import java.util.List;

import com.rentvideo.models.Video;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface VideoRepository extends JpaRepository<Video, Long> {
    boolean existsByVideoIdAndUser_UserId(Long videoId, Long userId);
    List<Video> findAllVideosByUser_userId(Long userId);
    List<Video> findAllByUser_UserId(Long userId);
}
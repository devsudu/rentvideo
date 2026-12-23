package com.rentvideo.services.implementations;

import java.util.List;
import java.util.Optional;

import com.rentvideo.dtos.GetVideoDto;
import com.rentvideo.models.Video;
import com.rentvideo.models.enums.AvailabilityStatus;
import com.rentvideo.repositories.VideoRepository;
import com.rentvideo.services.VideoService;
import com.rentvideo.exceptions.VideoNotFoundException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class VideoServiceImpl implements VideoService {

    @Autowired
    private VideoRepository videoRepository;

    @Override
    public Video createVideo(GetVideoDto getVideoDto) {
        Video videoToSave = Video.builder()
            .setTitle(getVideoDto.getTitle())
            .setDirector(getVideoDto.getDirector())
            .setGenre(getVideoDto.getGenre())
            .setAvailabilityStatus(AvailabilityStatus.AVAILABLE)
            .setUrl(getVideoDto.getUrl())
            .build();

        return videoRepository.save(videoToSave);
    }

    @Override
    public Video getVideoById(Long videoId) throws VideoNotFoundException{
        return videoRepository.findById(videoId).orElseThrow(() -> new VideoNotFoundException("Video with id "+videoId+" does not exists"));
    }

    @Override
    public Video updateTitleById(Long videoId, String title) throws VideoNotFoundException{
        Video fetchedVideo = getVideoById(videoId);
        Video videoToSave = Video.builder()
            .setSavedFields(fetchedVideo)
            .setTitle(title)
            .build();
        return videoRepository.save(videoToSave);
    }

    @Override
    public Video updateDirectorById(Long videoId, String director) throws VideoNotFoundException{
        Video fetchedVideo = getVideoById(videoId);
        Video videoToSave = Video.builder()
            .setSavedFields(fetchedVideo)
            .setDirector(director)
            .build();
        return videoRepository.save(videoToSave);
    }
}

package com.rentvideo.services;

import java.util.List;

import com.rentvideo.dtos.GetVideoDto;
import com.rentvideo.models.Video;
import com.rentvideo.exceptions.VideoNotFoundException;

public interface VideoService {
    Video createVideo(GetVideoDto getVideoDto);

    Video getVideoById(Long videoId) throws VideoNotFoundException;

    Video updateTitleById(Long videoId, String title) throws VideoNotFoundException;

    Video updateDirectorById(Long videoId, String director) throws VideoNotFoundException;
}
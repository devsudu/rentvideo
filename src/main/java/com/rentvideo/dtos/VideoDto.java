package com.rentvideo.dtos;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

import com.rentvideo.exceptions.RequiredParamException;
import com.rentvideo.models.Video;
import com.rentvideo.models.enums.AvailabilityStatus;

@Data
@NoArgsConstructor
public class VideoDto {
    private Long videoId;
    private String title;
    private String director;
    private String genre;
    private String url;
    private AvailabilityStatus availabilityStatus;
    private Date createdAt;
    private Date updatedAt;

    private VideoDto(Video video){
        this.videoId = video.getVideoId();
        this.title = video.getTitle();
        this.director = video.getDirector();
        this.genre = video.getGenre();
        this.url = video.getUrl();
        this.availabilityStatus = video.getAvailabilityStatus();
        this.createdAt = video.getCreatedAt();
        this.updatedAt = video.getUpdatedAt();
    }

    public static VideoDto from(Video video){
        return new VideoDto(video);
    }

    public boolean validateVideo() throws RequiredParamException{
        if(this.title == null || this.title.isBlank()) throw new RequiredParamException("title is required param");
        this.title = this.title.trim();

        if(this.director == null || this.director.isBlank()) throw new RequiredParamException("director is required param");
        this.director = this.director.trim();

        if(this.genre == null || this.genre.isBlank()) throw new RequiredParamException("genre is required param");
        this.genre = this.genre.trim();

        if(this.url == null || this.url.isBlank()) throw new RequiredParamException("url is required param");
        this.url = this.url.trim();

        return true;
    }
}

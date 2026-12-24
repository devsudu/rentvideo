package com.rentvideo.dtos;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

import com.rentvideo.exceptions.RequiredParamException;
import com.rentvideo.models.Video;

@Data
@NoArgsConstructor
public class GetVideoDto {
private Long videoId;
    private String title;
    private String director;
    private String genre;
    private String url;
    private Long userId;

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

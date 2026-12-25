package com.rentvideo.controllers;

import com.rentvideo.dtos.VideoDto;
import com.rentvideo.dtos.UserDto;
import com.rentvideo.dtos.GetVideoDto;
import com.rentvideo.exceptions.RequiredParamException;
import com.rentvideo.exceptions.VideoNotFoundException;
import com.rentvideo.exceptions.UserNotFoundException;
import com.rentvideo.models.Video;
import com.rentvideo.models.User;
import com.rentvideo.services.VideoService;
import com.rentvideo.services.UserService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/video")
public class VideoController {
    @Autowired
    private VideoService videoService;
    @Autowired
    private UserService userService;

    @PostMapping
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public ResponseEntity<VideoDto> createVideo(@RequestBody GetVideoDto getVideoDto) throws RequiredParamException, UserNotFoundException{
        getVideoDto.validateVideo();
        Video newVideo = videoService.createVideo(getVideoDto);
        VideoDto videoDtoRes = VideoDto.from(newVideo);
        return new ResponseEntity<VideoDto>(videoDtoRes, HttpStatus.OK);
    }

    @GetMapping
    @PreAuthorize("hasRole('ROLE_CUSTOMER')")
    public ResponseEntity<VideoDto> getVideoById(@RequestParam("id") Long videoId) throws VideoNotFoundException{
        Video video = videoService.getVideoById(videoId);
        VideoDto videoDtoRes = VideoDto.from(video);
        return new ResponseEntity<VideoDto>(videoDtoRes, HttpStatus.OK);
    }

    @PatchMapping("/id/{id}/title")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public ResponseEntity<VideoDto> updateTitleById(@PathVariable("id") Long videoId, @RequestParam("title") String title) throws RequiredParamException, UserNotFoundException, VideoNotFoundException{
        Video updatedVideo = videoService.updateTitleById(videoId, title);
        VideoDto videoDtoRes = VideoDto.from(updatedVideo);
        return new ResponseEntity<VideoDto>(videoDtoRes, HttpStatus.OK);
    }

    @PatchMapping("/id/{id}/director")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public ResponseEntity<VideoDto> updateDirectorById(@PathVariable("id") Long videoId, @RequestParam("director") String director) throws RequiredParamException, UserNotFoundException, VideoNotFoundException{
        Video updatedVideo = videoService.updateDirectorById(videoId, director);
        VideoDto videoDtoRes = VideoDto.from(updatedVideo);
        return new ResponseEntity<VideoDto>(videoDtoRes, HttpStatus.OK);
    }
}
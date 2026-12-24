package com.rentvideo.models;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.rentvideo.models.enums.AvailabilityStatus;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.ToString;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;

import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

@Entity
@Getter
@ToString
@NoArgsConstructor
@EntityListeners(AuditingEntityListener.class)
@Table(name = "videos")
public class Video {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long videoId;
    @NonNull
    private String title;
    private String director;
    @NonNull
    private String genre;
    private AvailabilityStatus availabilityStatus;
    private String url;
    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;
    @JsonIgnore
    @OneToMany(mappedBy = "video", cascade = {CascadeType.PERSIST, CascadeType.MERGE})
    private List<Rental> rentals = new ArrayList<>();
    @JsonIgnore
    @OneToMany(mappedBy = "video", cascade = {CascadeType.PERSIST, CascadeType.MERGE})
    private List<RentalHistory> rentalHistories = new ArrayList<>();
    @CreatedDate
    private Date createdAt;
    @LastModifiedDate
    private Date updatedAt;

    private Video(VideoBuilder videoBuilder){
        this.title = videoBuilder.getTitle();
        this.director = videoBuilder.getDirector();
        this.genre = videoBuilder.getGenre();
        this.availabilityStatus = videoBuilder.getAvailabilityStatus();
        this.url = videoBuilder.getUrl();
        this.user = videoBuilder.getUser();
    }

    public static VideoBuilder builder(){
        return new VideoBuilder();
    }

    @Getter
    public static class VideoBuilder{
        private Long videoId;
        private String title;
        private String director;
        private String genre;
        private AvailabilityStatus availabilityStatus;
        private String url;
        private User user;

        public VideoBuilder setTitle(String title) {
            this.title = title;
            return this;
        }
        public VideoBuilder setDirector(String director) {
            this.director = director;
            return this;
        }
        public VideoBuilder setGenre(String genre) {
            this.genre = genre;
            return this;
        }
        public VideoBuilder setAvailabilityStatus(AvailabilityStatus availabilityStatus) {
            this.availabilityStatus = AvailabilityStatus.AVAILABLE;
            return this;
        }
        public VideoBuilder setUrl(String url) {
            this.url = url;
            return this;
        }
        public VideoBuilder setUser(User user) {
            this.user = user;
            return this;
        }
        public VideoBuilder setSavedFields(Video video) {
            this.videoId = video.getVideoId();
            this.title = video.getTitle();
            this.director = video.getDirector();
            this.genre = video.getGenre();
            this.availabilityStatus = video.getAvailabilityStatus();
            this.url = video.getUrl();
            return this;
        }
        
        public Video build(){
            return new Video(this);
        }
    }
}

package com.rentvideo.models;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.NonNull;

import java.util.Date;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@Entity
@Getter
@NoArgsConstructor
@EntityListeners(AuditingEntityListener.class)
@Table(name = "rental")
public class Rental {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long rentalId;
    @NonNull
    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;
    @NonNull
    @ManyToOne
    @JoinColumn(name = "video_id")
    private Video video;
    private Date returnedDate;
    @CreatedDate
    private Date createdAt;
    @LastModifiedDate
    private Date updatedAt;

    private Rental(RentalBuilder rentalBuilder){
        this.user = rentalBuilder.getUser();
        this.video = rentalBuilder.getVideo();
    }

    public static RentalBuilder builder(){
        return new RentalBuilder();
    }

    @Getter
    public static class RentalBuilder{
        private User user;
        private Video video;

        public RentalBuilder setUser(User user) {
            this.user = user;
            return this;
        }
        public RentalBuilder setVideo(Video video) {
            this.video = video;
            return this;
        }
        public Rental build(){
            return new Rental(this);
        }
    }
}

// rental     user
//   1         1
//   M         1

// rental     video
//   1         1
//   M         1
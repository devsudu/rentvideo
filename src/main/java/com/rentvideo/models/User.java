package com.rentvideo.models;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.rentvideo.models.enums.UserRole;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.ToString;

import java.util.ArrayList;
import java.util.Collection;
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
import jakarta.persistence.OneToMany;
import jakarta.persistence.Column;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;

import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

@Entity
@Getter
@NoArgsConstructor
@ToString(exclude = {"videos", "rentals", "rentalHistories", "tokens"})
@EntityListeners(AuditingEntityListener.class)
@Table(name = "users")
public class User implements UserDetails {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long userId;
    private String firstName;
    private String lastName;
    @NonNull
    @Column(name = "user_name", unique = true, nullable = false)
    private String userName;
    @NonNull
    @Column(name = "email", unique = true, nullable = false)
    private String email;
    @NonNull
    private String password;
    @Enumerated(EnumType.STRING)
    private UserRole userRole;
    // @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnore
    @OneToMany(mappedBy = "user", cascade = {CascadeType.PERSIST, CascadeType.MERGE})
    private List<Video> videos = new ArrayList<>();
    @JsonIgnore
    @OneToMany(mappedBy = "user", cascade = {CascadeType.PERSIST, CascadeType.MERGE})
    private List<Rental> rentals = new ArrayList<>();
    @JsonIgnore
    @OneToMany(mappedBy = "user", cascade = {CascadeType.PERSIST, CascadeType.MERGE})
    private List<RentalHistory> rentalHistories = new ArrayList<>();
    @JsonIgnore
    @OneToMany(mappedBy = "user", cascade = {CascadeType.PERSIST, CascadeType.MERGE})
    private List<Token> tokens = new ArrayList<>();
    @CreatedDate
    private Date createdAt;
    @LastModifiedDate
    private Date updatedAt;

    private User(UserBuilder userBuilder){
        this.userId = userBuilder.getUserId();
        this.firstName = userBuilder.getFirstName();
        this.lastName = userBuilder.getLastName();
        this.userName = userBuilder.getUserName();
        this.email = userBuilder.getEmail();
        this.password = userBuilder.getPassword();
        this.userRole = userBuilder.getUserRole() == null || userBuilder.getUserRole().toString().isBlank() ? UserRole.ROLE_CUSTOMER : userBuilder.getUserRole();
    }

    public static UserBuilder builder(){
        return new UserBuilder();
    }

    @Getter
    public static class UserBuilder{
        private Long userId;
        private String firstName;
        private String lastName;
        private String userName;
        private String email;
        private String password;
        private UserRole userRole;

        public UserBuilder setFirstName(String firstName) {
            this.firstName = firstName;
            return this;
        }
        public UserBuilder setLastName(String lastName) {
            this.lastName = lastName;
            return this;
        }
        public UserBuilder setUserName(String userName) {
            this.userName = userName;
            return this;
        }
        public UserBuilder setEmail(String email) {
            this.email = email;
            return this;
        }
        public UserBuilder setPassword(String password) {
            this.password = password;
            return this;
        }
        public UserBuilder setUserRole(UserRole userRole) {
            if(userRole == null){
                this.userRole = UserRole.ROLE_CUSTOMER;
                return this;
            }
            this.userRole = userRole;
            return this;
        }
        public UserBuilder setSavedFields(User user) {
            this.userId = user.getUserId();
            this.firstName = user.getFirstName();
            this.lastName = user.getLastName();
            this.userName = user.getUsername();
            this.email = user.getEmail();
            this.password = user.getPassword();
            this.userRole = user.getUserRole();
            return this;
        }
        public User build(){
            return new User(this);
        }
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        // Spring Security expects roles prefixed with "ROLE_" (e.g., "ROLE_ADMIN")
        return List.of(new SimpleGrantedAuthority(this.userRole.toString()));
    }

    @Override
    public String getPassword() {
        return this.password;
    }

    @Override
    public String getUsername() {
        // Return whatever field you use for login (email or username)
        return this.email;
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return true;
    }
}

package com.rentvideo.models;

import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Getter
@NoArgsConstructor
public class Token extends BaseModel {
    private Long tokenId;
    private String token;
    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    private Token(TokenBuilder tokenBuilder){
        this.token = tokenBuilder.getToken();
        this.user = tokenBuilder.getUser();
    }

    public static TokenBuilder builder(){
        return new TokenBuilder();
    }

    @Getter
    public static class TokenBuilder{
        private Long tokenId;
        private String token;
        private User user;

        public TokenBuilder setTokenId(Long tokenId) {
            this.tokenId = tokenId;
            return this;
        }
        public TokenBuilder setToken(String token) {
            this.token = token;
            return this;
        }
        public TokenBuilder setUser(User user) {
            this.user = user;
            return this;
        }
       
        public Token build(){
            return new Token(this);
        }
        
    }
}

// Token User
//   1    1
//   M    1

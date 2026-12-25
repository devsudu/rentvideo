package com.rentvideo.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.rentvideo.models.Token;

@Repository
public interface TokenRepository extends JpaRepository<Token, Long> {
    List<Token> findAllTokenByUser_userId(Long userId);
}

package com.JWT.learning.service;

import com.JWT.learning.enteties.RefreshToken;
import com.JWT.learning.enteties.UserInfo;
import com.JWT.learning.repository.RefreshTokenRepository;
import com.JWT.learning.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class RefreshTokenService {

    @Autowired
    RefreshTokenRepository refreshTokenRepository;

    @Autowired
    UserRepository userRepository;

    public RefreshToken createRefreshToken(String userName){
        UserInfo userInfoExtracted = userRepository.findByUsername(username);
        RefreshToken refreshToken = RefreshToken.builder()
                .userInfo(userInfoExtracted)
                .token(UUID.reandomUUID().toString())
                .expiryDate(Instant.now().plusMillis(600000))
                .build();
        return refreshTokenRepository.save(refreshToken);
    }

    public RefreshToken verifyExpiration(RefreshToken token){
        if(token.getExpiryDate().compareTo(Instant.now())<0){
            refreshTokenRepository.delete(token);
            throw new RuntimeException(token.getToken() + "Refresh token is expired. Please make a new login..!")
        }
        return token;
    }

    //this is just a practice to call repository stuff in service instead in controller
    public Optional<RefreshToken>findByToken(String token){
        return refreshTokenRepository.findByToken()
    }
}

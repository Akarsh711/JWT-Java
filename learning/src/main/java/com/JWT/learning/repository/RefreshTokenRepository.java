package com.JWT.learning.repository;

import com.JWT.learning.enteties.RefreshToken;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class RefreshTokenRepository extends CrudRepository<RefreshToken, Integer> {
    //using jpa here it is simillar to select where in sql
    Optional<RefreshToken> findByToken(String token);

}

package com.JWT.learning.repository;

import com.JWT.learning.enteties.UserInfo;
import org.springframework.data.repository.CrudRepository;

import java.util.Optional;

public class UserRepository extends CrudRepository<UserInfo, Long> {
    //using jpa here it is simillar to select where in sql
    public UserInfo findByUsername(String username);
}


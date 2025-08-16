package com.JWT.learning.model;

import com.JWT.learning.enteties.UserInfo;
import com.fasterxml.jackson.databind.PropertyNamingStrategy;
import com.fasterxml.jackson.databind.annotation.JsonNaming;

@JsonNaming(PropertyNamingStrategy.SnakeCaseStrategy.class)
public class UserInfoDto extends UserInfo {
    private String username;

    private String lastName;

    private Long phoneNumber;

    private String email;
}

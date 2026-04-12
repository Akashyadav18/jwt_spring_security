package com.JwtSpringSecurity.service;

import com.JwtSpringSecurity.entity.UserEntity;

public interface UserService {

    UserEntity getUserFromUsername(String username);

    UserEntity createUser(UserEntity user);
}

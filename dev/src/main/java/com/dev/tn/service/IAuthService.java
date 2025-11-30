package com.dev.tn.service;

import com.dev.tn.entity.User;

public interface IAuthService {
    public String register(User user) ;
    public User login(String email, String password) ;

}

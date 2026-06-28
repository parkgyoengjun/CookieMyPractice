package com.example.Cookie.service;

import com.example.Cookie.domain.User;
import com.example.Cookie.repository.CookieRepository;
import org.springframework.stereotype.Service;

@Service
public class CookieService {

    private final CookieRepository repository;

    public CookieService(CookieRepository repository) {
        this.repository = repository;
    }

    public User login(String username, String password) {
        User loginId = repository.findById(username);

        if (loginId != null) {
            if (loginId.getPassword().equals(password)) {
                return loginId;
            }
            System.out.println("Service - not found loginUsername = 2");
            return null;
        } else {
            System.out.println("Service - not found loginUsername = 1");
            return null;
        }

    }
}///

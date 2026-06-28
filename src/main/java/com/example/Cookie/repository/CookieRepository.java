package com.example.Cookie.repository;

import com.example.Cookie.domain.User;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.Map;

@Repository
public class CookieRepository {

    private final Map<String, User> map = new HashMap<>();

    public CookieRepository() {
        map.put("admin", new User("관리자", "1234"));
    }

    public User findById(String username) {
        if (username != null) {
            return map.get(username);
        } else {
            System.out.println("Repository - not found username");
            return null;
        }
    }
}///

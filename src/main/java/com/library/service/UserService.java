package com.library.service;

import com.library.entity.Borrow;
import jakarta.servlet.http.HttpSession;

import java.util.List;

public interface UserService {
    boolean auth(String username, String password, HttpSession session);
}

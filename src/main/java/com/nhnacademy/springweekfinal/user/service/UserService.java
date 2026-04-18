package com.nhnacademy.springweekfinal.user.service;

import com.nhnacademy.springweekfinal.user.domain.User;

public interface UserService {
    User login(String loginId, String password);
}

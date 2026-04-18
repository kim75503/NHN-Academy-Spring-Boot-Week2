package com.nhnacademy.springweekfinal.user.service.impl;

import com.nhnacademy.springweekfinal.user.domain.User;
import com.nhnacademy.springweekfinal.user.exception.InvalidPasswordException;
import com.nhnacademy.springweekfinal.user.exception.UserNotFoundException;
import com.nhnacademy.springweekfinal.user.repository.UserRepository;
import com.nhnacademy.springweekfinal.user.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    @Override
    public User login(String loginId, String password) {
        User user = userRepository.findByLoginId(loginId)
                .orElseThrow(() -> new UserNotFoundException(loginId));

        if (!user.getUserPassword().equals(password)) {
            throw new InvalidPasswordException();
        }

        return user;
    }
}

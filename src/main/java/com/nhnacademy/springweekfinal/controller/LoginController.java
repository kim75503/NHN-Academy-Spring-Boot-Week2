package com.nhnacademy.springweekfinal.controller;

import com.nhnacademy.springweekfinal.user.domain.User;
import com.nhnacademy.springweekfinal.user.dto.LoginRequest;
import com.nhnacademy.springweekfinal.user.exception.InvalidPasswordException;
import com.nhnacademy.springweekfinal.user.exception.UserNotFoundException;
import com.nhnacademy.springweekfinal.user.service.UserService;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Slf4j
@Controller
@RequestMapping("/cs")
@RequiredArgsConstructor
public class LoginController {

    private final UserService userService;

    @GetMapping("/login")
    public String loginForm(Model model, HttpSession session) {
        if (session.getAttribute("loginUser") != null) {
            return redirectByRole((User) session.getAttribute("loginUser"));
        }
        model.addAttribute("loginRequest", new LoginRequest());
        return "cs/login";
    }

    @PostMapping("/login")
    public String login(@Valid LoginRequest loginRequest,
                        BindingResult bindingResult,
                        HttpSession session,
                        Model model) {
        if (bindingResult.hasErrors()) {
            return "cs/login";
        }

        try {
            User user = userService.login(loginRequest.getLoginId(), loginRequest.getUserPassword());
            session.setAttribute("loginUser", user);
            return redirectByRole(user);
        } catch (UserNotFoundException e) {
            log.warn("[LOGIN FAIL] 유저 없음: {}", loginRequest.getLoginId());
            model.addAttribute("errorMessage", "아이디 또는 비밀번호가 올바르지 않습니다.");
            return "cs/login";
        } catch (InvalidPasswordException e) {
            log.warn("[LOGIN FAIL] 비밀번호 불일치: {}", loginRequest.getLoginId());
            model.addAttribute("errorMessage", "아이디 또는 비밀번호가 올바르지 않습니다.");
            return "cs/login";
        }
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/cs/login";
    }

    private String redirectByRole(User user) {
        if ("ROLE_ADMIN".equals(user.getRole())) {
            return "redirect:/cs/admin";
        }
        return "redirect:/cs/";
    }
}

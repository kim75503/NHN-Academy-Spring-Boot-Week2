package com.nhnacademy.springweekfinal.controller;

import com.nhnacademy.springweekfinal.cs.domain.CS;
import com.nhnacademy.springweekfinal.cs.dto.CSAnswerRequest;
import com.nhnacademy.springweekfinal.cs.exception.AlreadyAnsweredException;
import com.nhnacademy.springweekfinal.cs.service.CSService;
import com.nhnacademy.springweekfinal.user.domain.User;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/cs/admin")
@RequiredArgsConstructor
public class AdminController {

    private static final String SESSION_USER = "loginUser";

    private final CSService csService;

    // 미답변 문의 목록 (관리자 메인)
    @GetMapping
    public String unansweredList(HttpSession session, Model model) {
        User staff = (User) session.getAttribute(SESSION_USER);
        List<CS> inquiries = csService.getUnansweredInquiries();

        model.addAttribute("inquiries", inquiries);
        model.addAttribute("loginUser", staff);
        return "admin/main";
    }

    // 답변하기 폼
    @GetMapping("/answer/{csId}")
    public String answerForm(@PathVariable Long csId, Model model) {
        CS cs = csService.getInquiry(csId);

        if (cs.isAnswered()) {
            return "redirect:/cs/admin";
        }

        model.addAttribute("cs", cs);
        model.addAttribute("csAnswerRequest", new CSAnswerRequest());
        return "admin/answer";
    }

    // 답변하기 처리
    @PostMapping("/answer/{csId}")
    public String submitAnswer(@PathVariable Long csId,
                               @Valid CSAnswerRequest csAnswerRequest,
                               BindingResult bindingResult,
                               HttpSession session,
                               Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("cs", csService.getInquiry(csId));
            return "admin/answer";
        }

        User staff = (User) session.getAttribute(SESSION_USER);

        try {
            csService.answer(csId, staff, csAnswerRequest);
        } catch (AlreadyAnsweredException e) {
            model.addAttribute("errorMessage", e.getMessage());
            model.addAttribute("cs", csService.getInquiry(csId));
            return "admin/answer";
        }

        return "redirect:/cs/admin";
    }
}

package com.nhnacademy.springweekfinal.controller;

import com.nhnacademy.springweekfinal.cs.domain.CS;
import com.nhnacademy.springweekfinal.cs.dto.CSInquiryRequest;
import com.nhnacademy.springweekfinal.cs.service.CSService;
import com.nhnacademy.springweekfinal.cs.util.ImageData;
import com.nhnacademy.springweekfinal.cs.util.ProductFile;
import com.nhnacademy.springweekfinal.user.domain.User;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/cs")
@RequiredArgsConstructor
public class CustomerController {

    private static final String SESSION_USER = "loginUser";
    private static final List<String> ALLOWED_MIME_TYPES = List.of(
            "image/gif", "image/jpeg", "image/jpg", "image/png"
    );

    private final CSService csService;

    // 내 문의 목록 (메인)
    @GetMapping("/")
    public String myInquiries(@RequestParam(required = false) CS.Category category,
                              HttpSession session,
                              Model model) {
        User user = (User) session.getAttribute(SESSION_USER);

        List<CS> inquiries = (category != null)
                ? csService.getMyInquiriesByCategory(user, category)
                : csService.getMyInquiries(user);

        model.addAttribute("inquiries", inquiries);
        model.addAttribute("selectedCategory", category);
        model.addAttribute("categories", CS.Category.values());
        model.addAttribute("loginUser", user);
        return "cs/main";
    }

    // 문의하기 폼
    @GetMapping("/inquiry")
    public String inquiryForm(Model model) {
        model.addAttribute("csInquiryRequest", new CSInquiryRequest());
        model.addAttribute("categories", CS.Category.values());
        return "cs/inquiry";
    }

    // 문의하기 처리
    @PostMapping("/inquiry")
    public String submitInquiry(@Valid CSInquiryRequest csInquiryRequest,
                                BindingResult bindingResult,
                                @RequestParam(value = "files", required = false) List<MultipartFile> files,
                                HttpSession session,
                                Model model) throws IOException {
        if (bindingResult.hasErrors()) {
            model.addAttribute("categories", CS.Category.values());
            return "cs/inquiry";
        }

        List<ImageData> images = new ArrayList<>();
        if (files != null) {
            for (MultipartFile file : files) {
                if (file.isEmpty()) continue;

                String mimeType = file.getContentType();
                if (mimeType == null || !ALLOWED_MIME_TYPES.contains(mimeType)) {
                    model.addAttribute("fileError", "이미지 파일(gif, jpg, jpeg, png)만 업로드 가능합니다.");
                    model.addAttribute("categories", CS.Category.values());
                    return "cs/inquiry";
                }

                ImageData imageData = ProductFile.toBase64ImageData(file);
                if (imageData != null) {
                    images.add(imageData);
                }
            }
        }

        User user = (User) session.getAttribute(SESSION_USER);
        csService.createInquiry(user, csInquiryRequest, images);

        return "redirect:/cs/";
    }

    // 문의 상세
    @GetMapping("/detail/{csId}")
    public String inquiryDetail(@PathVariable Long csId,
                                HttpSession session,
                                Model model) {
        User user = (User) session.getAttribute(SESSION_USER);
        CS cs = csService.getInquiry(csId);

        // 본인 문의만 조회 가능
        if (!cs.getUser().getUserId().equals(user.getUserId())) {
            return "redirect:/cs/";
        }

        model.addAttribute("cs", cs);
        model.addAttribute("loginUser", user);
        return "cs/detail";
    }
}

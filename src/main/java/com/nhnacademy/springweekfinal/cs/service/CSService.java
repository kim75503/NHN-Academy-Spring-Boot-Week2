package com.nhnacademy.springweekfinal.cs.service;

import com.nhnacademy.springweekfinal.cs.domain.CS;
import com.nhnacademy.springweekfinal.cs.dto.CSAnswerRequest;
import com.nhnacademy.springweekfinal.cs.dto.CSInquiryRequest;
import com.nhnacademy.springweekfinal.cs.util.ImageData;
import com.nhnacademy.springweekfinal.user.domain.User;

import java.util.List;

public interface CSService {

    CS createInquiry(User customer, CSInquiryRequest request, List<ImageData> images);

    CS getInquiry(Long csId);

    List<CS> getMyInquiries(User customer);

    List<CS> getMyInquiriesByCategory(User customer, CS.Category category);

    List<CS> getUnansweredInquiries();

    void answer(Long csId, User staff, CSAnswerRequest request);
}

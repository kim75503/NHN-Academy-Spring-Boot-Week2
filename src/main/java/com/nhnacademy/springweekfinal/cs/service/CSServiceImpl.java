package com.nhnacademy.springweekfinal.cs.service;

import com.nhnacademy.springweekfinal.cs.domain.CS;
import com.nhnacademy.springweekfinal.cs.domain.CSAnswer;
import com.nhnacademy.springweekfinal.cs.domain.CSImage;
import com.nhnacademy.springweekfinal.cs.dto.CSAnswerRequest;
import com.nhnacademy.springweekfinal.cs.dto.CSInquiryRequest;
import com.nhnacademy.springweekfinal.cs.exception.AlreadyAnsweredException;
import com.nhnacademy.springweekfinal.cs.exception.CSNotFoundException;
import com.nhnacademy.springweekfinal.cs.repository.CSAnswerRepository;
import com.nhnacademy.springweekfinal.cs.repository.CSRepository;
import com.nhnacademy.springweekfinal.cs.util.ImageData;
import com.nhnacademy.springweekfinal.user.domain.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class CSServiceImpl implements CSService {

    private final CSRepository csRepository;
    private final CSAnswerRepository csAnswerRepository;

    @Override
    @Transactional
    public CS createInquiry(User customer, CSInquiryRequest request, List<ImageData> images) {
        CS cs = new CS(customer, request.getCsTitle(), request.getCsCategory(), request.getCsText());
        CS saved = csRepository.save(cs);

        for (ImageData imageData : images) {
            CSImage csImage = new CSImage(saved, imageData.getBase64Data(), imageData.getMimeType());
            saved.getImages().add(csImage);
        }

        return saved;
    }

    @Override
    public CS getInquiry(Long csId) {
        return csRepository.findByIdWithDetails(csId)
                .orElseThrow(() -> new CSNotFoundException(csId));
    }

    @Override
    public List<CS> getMyInquiries(User customer) {
        return csRepository.findByUserOrderByCreatedAtDesc(customer);
    }

    @Override
    public List<CS> getMyInquiriesByCategory(User customer, CS.Category category) {
        return csRepository.findByUserAndCsCategoryOrderByCreatedAtDesc(customer, category);
    }

    @Override
    public List<CS> getUnansweredInquiries() {
        return csRepository.findByAnsweredFalseOrderByCreatedAtDesc();
    }

    @Override
    @Transactional
    public void answer(Long csId, User staff, CSAnswerRequest request) {
        CS cs = csRepository.findByIdWithDetails(csId)
                .orElseThrow(() -> new CSNotFoundException(csId));

        if (cs.isAnswered()) {
            throw new AlreadyAnsweredException(csId);
        }

        CSAnswer csAnswer = new CSAnswer(staff, cs, request.getAnswerText());
        csAnswerRepository.save(csAnswer);
        cs.markAnswered();
    }
}

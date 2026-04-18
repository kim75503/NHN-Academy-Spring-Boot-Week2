package com.nhnacademy.springweekfinal.cs.service;

import com.nhnacademy.springweekfinal.cs.domain.CS;
import com.nhnacademy.springweekfinal.cs.domain.CSAnswer;
import com.nhnacademy.springweekfinal.cs.dto.CSAnswerRequest;
import com.nhnacademy.springweekfinal.cs.dto.CSInquiryRequest;
import com.nhnacademy.springweekfinal.cs.exception.AlreadyAnsweredException;
import com.nhnacademy.springweekfinal.cs.exception.CSNotFoundException;
import com.nhnacademy.springweekfinal.cs.repository.CSAnswerRepository;
import com.nhnacademy.springweekfinal.cs.repository.CSRepository;
import com.nhnacademy.springweekfinal.cs.util.ImageData;
import com.nhnacademy.springweekfinal.user.domain.CSStaff;
import com.nhnacademy.springweekfinal.user.domain.Customer;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class CSServiceTest {

    @Mock
    private CSRepository csRepository;

    @Mock
    private CSAnswerRepository csAnswerRepository;

    @InjectMocks
    private CSServiceImpl csService;

    private Customer customer;
    private CSStaff staff;
    private CS cs;

    @BeforeEach
    void setUp() {
        customer = new Customer("user01", "홍길동", "pass1234");
        staff = new CSStaff("admin01", "이관리", "admin1234");
        cs = new CS(customer, "테스트 문의", CS.Category.DISCONTENT, "본문 내용입니다.");
    }

    @Test
    @DisplayName("문의하기 생성 성공 (이미지 없음)")
    void createInquiry_noImages() {
        CSInquiryRequest request = new CSInquiryRequest();
        request.setCsTitle("테스트 제목");
        request.setCsCategory(CS.Category.PROPOSAL);
        request.setCsText("본문");

        given(csRepository.save(any(CS.class))).willReturn(cs);

        CS result = csService.createInquiry(customer, request, List.of());

        assertThat(result).isNotNull();
        verify(csRepository).save(any(CS.class));
    }

    @Test
    @DisplayName("문의하기 생성 성공 (이미지 포함)")
    void createInquiry_withImages() {
        CSInquiryRequest request = new CSInquiryRequest();
        request.setCsTitle("이미지 첨부 문의");
        request.setCsCategory(CS.Category.ETC);
        request.setCsText("본문");

        List<ImageData> images = List.of(new ImageData("base64data", "image/jpeg"));

        given(csRepository.save(any(CS.class))).willReturn(cs);

        CS result = csService.createInquiry(customer, request, images);

        assertThat(result).isNotNull();
        verify(csRepository).save(any(CS.class));
    }

    @Test
    @DisplayName("존재하지 않는 문의 조회 시 CSNotFoundException 발생")
    void getInquiry_notFound() {
        given(csRepository.findByIdWithDetails(999L)).willReturn(Optional.empty());

        assertThatThrownBy(() -> csService.getInquiry(999L))
                .isInstanceOf(CSNotFoundException.class);
    }

    @Test
    @DisplayName("미답변 문의 목록 조회")
    void getUnansweredInquiries() {
        given(csRepository.findByAnsweredFalseOrderByCreatedAtDesc()).willReturn(List.of(cs));

        List<CS> result = csService.getUnansweredInquiries();

        assertThat(result).hasSize(1);
        assertThat(result.get(0).isAnswered()).isFalse();
    }

    @Test
    @DisplayName("답변 성공")
    void answer_success() {
        CSAnswerRequest request = new CSAnswerRequest();
        request.setAnswerText("답변 내용입니다.");

        given(csRepository.findByIdWithDetails(1L)).willReturn(Optional.of(cs));
        given(csAnswerRepository.save(any(CSAnswer.class))).willReturn(any());

        csService.answer(1L, staff, request);

        assertThat(cs.isAnswered()).isTrue();
        verify(csAnswerRepository).save(any(CSAnswer.class));
    }

    @Test
    @DisplayName("이미 답변된 문의에 답변 시 AlreadyAnsweredException 발생")
    void answer_alreadyAnswered() {
        cs.markAnswered();

        CSAnswerRequest request = new CSAnswerRequest();
        request.setAnswerText("중복 답변");

        given(csRepository.findByIdWithDetails(1L)).willReturn(Optional.of(cs));

        assertThatThrownBy(() -> csService.answer(1L, staff, request))
                .isInstanceOf(AlreadyAnsweredException.class);
    }

    @Test
    @DisplayName("내 문의 목록 조회")
    void getMyInquiries() {
        given(csRepository.findByUserOrderByCreatedAtDesc(customer)).willReturn(List.of(cs));

        List<CS> result = csService.getMyInquiries(customer);

        assertThat(result).hasSize(1);
    }

    @Test
    @DisplayName("분류별 문의 목록 조회")
    void getMyInquiriesByCategory() {
        given(csRepository.findByUserAndCsCategoryOrderByCreatedAtDesc(customer, CS.Category.DISCONTENT))
                .willReturn(List.of(cs));

        List<CS> result = csService.getMyInquiriesByCategory(customer, CS.Category.DISCONTENT);

        assertThat(result).hasSize(1);
        assertThat(result.get(0).getCsCategory()).isEqualTo(CS.Category.DISCONTENT);
    }
}

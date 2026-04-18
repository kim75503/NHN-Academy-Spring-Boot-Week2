package com.nhnacademy.springweekfinal.cs.dto;

import com.nhnacademy.springweekfinal.cs.domain.CS;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CSInquiryRequest {

    @NotBlank(message = "제목은 필수입니다.")
    @Size(min = 2, max = 200, message = "제목은 2자 이상 200자 이하여야 합니다.")
    private String csTitle;

    @NotNull(message = "분류를 선택해주세요.")
    private CS.Category csCategory;

    @NotBlank(message = "본문은 필수입니다.")
    @Size(max = 40000, message = "본문은 40,000자 이하여야 합니다.")
    private String csText;
}

package com.nhnacademy.springweekfinal.cs.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CSAnswerRequest {

    @NotBlank(message = "답변 내용은 필수입니다.")
    @Size(min = 1, max = 40000, message = "답변은 1자 이상 40,000자 이하여야 합니다.")
    private String answerText;
}

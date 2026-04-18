package com.nhnacademy.springweekfinal.cs.exception;

public class AlreadyAnsweredException extends RuntimeException {
    public AlreadyAnsweredException(Long csId) {
        super("이미 답변된 문의입니다: " + csId);
    }
}

package com.nhnacademy.springweekfinal.cs.exception;

public class CSNotFoundException extends RuntimeException {
    public CSNotFoundException(Long csId) {
        super("문의를 찾을 수 없습니다: " + csId);
    }
}

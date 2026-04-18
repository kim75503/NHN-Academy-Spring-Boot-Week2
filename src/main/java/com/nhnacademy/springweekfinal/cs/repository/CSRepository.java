package com.nhnacademy.springweekfinal.cs.repository;

import com.nhnacademy.springweekfinal.cs.domain.CS;
import com.nhnacademy.springweekfinal.user.domain.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface CSRepository extends JpaRepository<CS, Long> {

    // 상세 페이지: images, answer, answer.staff까지 한 번에 로딩
    @Query("SELECT DISTINCT c FROM CS c " +
           "LEFT JOIN FETCH c.images " +
           "LEFT JOIN FETCH c.answer " +
           "WHERE c.csId = :csId")
    Optional<CS> findByIdWithDetails(@Param("csId") Long csId);

    // 특정 고객의 전체 문의 목록 (최신순) - user는 EAGER라 자동 로딩
    List<CS> findByUserOrderByCreatedAtDesc(User user);

    // 특정 고객의 분류별 문의 목록 (최신순)
    List<CS> findByUserAndCsCategoryOrderByCreatedAtDesc(User user, CS.Category csCategory);

    // 미답변 문의 전체 - user는 EAGER라 자동 로딩
    List<CS> findByAnsweredFalseOrderByCreatedAtDesc();
}

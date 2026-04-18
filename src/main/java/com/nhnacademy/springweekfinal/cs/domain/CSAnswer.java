package com.nhnacademy.springweekfinal.cs.domain;

import com.nhnacademy.springweekfinal.user.domain.User;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Getter
@NoArgsConstructor
@Entity
@Table(name = "cs_answer")
public class CSAnswer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "answer_id")
    private Long answerId;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "user_id", nullable = false)
    private User staff;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cs_id", nullable = false, unique = true)
    private CS cs;

    @Lob
    @Column(name = "answer_text", nullable = false, columnDefinition = "LONGTEXT")
    private String answerText;

    @Column(name = "answered_at", nullable = false)
    private LocalDateTime answeredAt;

    public CSAnswer(User staff, CS cs, String answerText) {
        this.staff = staff;
        this.cs = cs;
        this.answerText = answerText;
        this.answeredAt = LocalDateTime.now();
    }
}

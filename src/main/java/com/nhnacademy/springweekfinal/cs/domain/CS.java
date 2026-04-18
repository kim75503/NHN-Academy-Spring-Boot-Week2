package com.nhnacademy.springweekfinal.cs.domain;

import com.nhnacademy.springweekfinal.user.domain.User;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Getter
@NoArgsConstructor
@Entity
@Table(name = "cs")
public class CS {

    @Getter
    public enum Category {
        DISCONTENT("불만 접수"),
        PROPOSAL("제안"),
        EXCHANGE("환불/교환"),
        PRAISE("칭찬해요"),
        ETC("기타 문의");

        private final String displayName;

        Category(String displayName) {
            this.displayName = displayName;
        }
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "cs_id")
    private Long csId;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(name = "cs_title", nullable = false, length = 200)
    private String csTitle;

    @Enumerated(EnumType.STRING)
    @Column(name = "cs_category", nullable = false)
    private Category csCategory;

    @Lob
    @Column(name = "cs_text", nullable = false, columnDefinition = "LONGTEXT")
    private String csText;

    @Column(name = "is_answered", nullable = false)
    private boolean answered;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;

    @OneToMany(mappedBy = "cs", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<CSImage> images = new ArrayList<>();

    @OneToOne(mappedBy = "cs", cascade = CascadeType.ALL, orphanRemoval = true)
    private CSAnswer answer;

    public CS(User user, String csTitle, Category csCategory, String csText) {
        this.user = user;
        this.csTitle = csTitle;
        this.csCategory = csCategory;
        this.csText = csText;
        this.answered = false;
        this.createdAt = LocalDateTime.now();
    }

    public void markAnswered() {
        this.answered = true;
    }
}

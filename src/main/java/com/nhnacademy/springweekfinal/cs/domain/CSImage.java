package com.nhnacademy.springweekfinal.cs.domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
@Entity
@Table(name = "cs_image")
public class CSImage {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "cs_image_id")
    private Long csImageId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cs_id", nullable = false)
    private CS cs;

    @Lob
    @Column(name = "cs_image", nullable = false, columnDefinition = "LONGTEXT")
    private String csImage;

    @Column(name = "cs_image_type", nullable = false, length = 100)
    private String csImageType;

    public CSImage(CS cs, String csImage, String csImageType) {
        this.cs = cs;
        this.csImage = csImage;
        this.csImageType = csImageType;
    }
}

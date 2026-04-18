package com.nhnacademy.springweekfinal.cs.util;

import lombok.*;


@Getter
@Setter
public class ImageData {
    private final String base64Data;
    private final String mimeType;

    public ImageData(String base64Data, String mimeType) {
        this.base64Data = base64Data;
        this.mimeType = mimeType;
    }

}
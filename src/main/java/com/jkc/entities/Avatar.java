package com.jkc.entities;

import jakarta.persistence.Embeddable;
import lombok.Data;

@Embeddable
@Data
public class Avatar {

    private String publicId;
    private String url;
}

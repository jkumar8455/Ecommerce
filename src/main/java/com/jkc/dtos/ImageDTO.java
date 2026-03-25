package com.jkc.dtos;


import jakarta.persistence.*;
import lombok.Data;

@Data
public class ImageDTO {

    private String publicId;

    private String url;
}

package com.jkc.dtos;

import com.jkc.entities.User;
import jakarta.persistence.*;
import lombok.Data;

@Data
public class ReviewDTO {

    private User user;

    private String name;

    private Double rating;

    private String comment;
}

package com.jkc.dtos;

import com.jkc.entities.Image;
import com.jkc.entities.Review;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.List;


@Data
public class ProductDTO {

    private Long id;
    @NotEmpty(message = "{product.name.notEmpty}")
    private String name;
    @NotEmpty(message = "{product.description.notEmpty}")
    private String description;

    @NotNull(message = "{product.price.notNull}")
    @Min(value = 100,message = "{product.price.min}")
    @Max(value = 1000_000_000,message = "{product.price.max}")
    private Double price;

    private Double ratings = 0.0;

    private List<ImageDTO> images;

    @NotEmpty(message = "{product.category.notEmpty}")
    private String category;

    private Integer stock = 1;

    private Integer numOfReviews = 0;

    private List<ReviewDTO> reviews;

}

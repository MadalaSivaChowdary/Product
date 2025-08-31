package org.sivaproject.product.entity;

import java.util.List;

import org.sivaproject.product.dto.Dimensions;
import org.sivaproject.product.dto.Meta;
import org.sivaproject.product.dto.Review;

import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class Product {

    @Id
    private Integer id;

    private String title;

    @Column(length = 2000)
    private String description;

    private String category;

    private String subcategory;

    private Double price;

    private Float discountPercentage;

    private Double rating;

    private Integer stock;

    @ElementCollection
    private List<String> tags;

    private String brand;

    private String sku;

    private Double weight;

    @Embedded
    private Dimensions dimensions;

    private String warrantyInformation;

    private String shippingInformation;

    private String availabilityStatus;

    @ElementCollection
    private List<Review> reviews;

    @Embedded
    private Meta meta;

    private String returnPolicy;

    private Integer minimumOrderQuantity;

    @ElementCollection
    @Column(length = 1000)
    private List<String> images;

    private String thumbnail;
}

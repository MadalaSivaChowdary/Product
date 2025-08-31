package org.sivaproject.product.dto;

import java.time.LocalDateTime;

import jakarta.persistence.Embeddable;
import lombok.Data;

@Embeddable
@Data
public class Review {
private String rating;
private String comment;
private LocalDateTime date;
private String reviewerName;
private String reviewerEmail;

}

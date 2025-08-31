package org.sivaproject.product.dto;

import java.time.LocalDateTime;

import org.hibernate.annotations.UpdateTimestamp;
import org.springframework.data.annotation.CreatedBy;

import jakarta.persistence.Embeddable;
import lombok.Data;

@Embeddable
@Data
public class Meta {
	
	@CreatedBy
    private LocalDateTime createdTime;

	@UpdateTimestamp
    private LocalDateTime updatedTime;
    private String barcode;
    private String qrCode;
    
	
    
    
}

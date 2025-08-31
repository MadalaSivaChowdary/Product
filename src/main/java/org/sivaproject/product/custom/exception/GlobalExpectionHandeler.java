package org.sivaproject.product.custom.exception;

import java.time.LocalDateTime;

import org.sivaproject.product.dto.ErrorResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import io.swagger.v3.oas.annotations.Hidden;

@Hidden
@RestControllerAdvice
public class GlobalExpectionHandeler {

	@ExceptionHandler(ProductException.class)
	public ResponseEntity<ErrorResponse> productMessages(ProductException message){
		return ResponseEntity.ok(new ErrorResponse(message.getErrorCode(), message.getMessage(), LocalDateTime.now()));
	
	}
}

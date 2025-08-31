package org.sivaproject.product.custom.exception;

public class ProductException extends Exception {

	private static final long serialVersionUID = 1L;

	private String errorCode;
	
	public ProductException(String exception ,String errorCode) {
		super(exception);
		this.errorCode = errorCode;
	}
	
	
	public String getErrorCode() {
		return errorCode;
	}
}

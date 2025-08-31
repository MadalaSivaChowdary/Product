package org.sivaproject.product.security.config;

import org.springframework.stereotype.Component;

@Component
public class SecurityConstants {
	public static final String[] WHITE_LIST_URL = {
		    "/api/v1/auth/**",
		    "/api/auth/**",
		    "/api/test/**",
		    "/v2/api-docs",
		    "/v3/api-docs/**",
		    "/swagger-resources/**",
		    "/configuration/ui",
		    "/configuration/security",
		    "/swagger-ui/**",
		    "/swagger-ui.html",
		    "/webjars/**",
		    "/authenticate",
		    "/login",
		    "/product/hello",
		    "/product/swagger-ui/index.html",
			/*
			 * "/product/swagger-ui/**", "/product/v3/api-docs/**"
			 */
		};
}
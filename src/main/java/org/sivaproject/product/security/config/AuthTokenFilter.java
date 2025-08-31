package org.sivaproject.product.security.config;

import java.io.IOException;

import java.util.Arrays;
import java.util.List;

import org.sivaproject.product.util.JwtUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class AuthTokenFilter extends OncePerRequestFilter {
	@Autowired
	private JwtUtils jwtUtils;
	

	private static final Logger logger = LoggerFactory.getLogger(AuthTokenFilter.class);

	 @Override
	    protected void doFilterInternal(HttpServletRequest request,
	                                    HttpServletResponse response,
	                                    FilterChain filterChain) throws ServletException, IOException {
		 
		 
			 String path = request.getRequestURI();
			  // ✅ Skip URLs that match whitelist
		     if (Arrays.stream( SecurityConstants.WHITE_LIST_URL).anyMatch(path::startsWith)) {
		         response.setStatus(HttpServletResponse.SC_OK);
		         filterChain.doFilter(request, response);
		         return;
		     }
	        String token = request.getHeader("Authorization");
	     
	        if (token != null && token.startsWith("Bearer ")) {
	            token = token.substring(7);
	            if (jwtUtils.validateJwtToken(token)) {
	                String username = jwtUtils.getUserNameFromJwtToken(token);
	               List<SimpleGrantedAuthority> authorities = jwtUtils.extractAuthorities(token);

	                UsernamePasswordAuthenticationToken auth =
	                    new UsernamePasswordAuthenticationToken(username, null, authorities);
	                SecurityContextHolder.getContext().setAuthentication(auth);
	            }
	        }
	        filterChain.doFilter(request, response);
	    }


	
}
package com.hotel.management.authservice.config;

import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.hotel.management.authservice.exception.ExpiredJwtTokenException;
import com.hotel.management.authservice.exception.InvalidJwtException;
import com.hotel.management.authservice.util.JwtUtil;

import io.jsonwebtoken.Claims;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class JwtFilter extends OncePerRequestFilter {

	private final JwtUtil jwtUtil;

	@Autowired
	public JwtFilter(JwtUtil jwtUtil) {
		this.jwtUtil = jwtUtil;
	}

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {

		try {
			String authHeader = request.getHeader("Authorization");

			if (authHeader != null && authHeader.startsWith("Bearer ")) {
				String token = authHeader.substring(7);

				Claims claims = jwtUtil.extractClaims(token);
				String username = claims.getSubject();

				@SuppressWarnings("unchecked")
				List<String> roles = claims.get("roles", List.class);

				var authorities = roles.stream().map(SimpleGrantedAuthority::new).toList();

				UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(username,
						null, authorities);

				authentication.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));

				SecurityContextHolder.getContext().setAuthentication(authentication);
			}

			filterChain.doFilter(request, response);

		} catch (ExpiredJwtTokenException ex) {
			sendError(response, HttpStatus.UNAUTHORIZED, ex.getMessage());
		} catch (InvalidJwtException ex) {
			sendError(response, HttpStatus.UNAUTHORIZED, ex.getMessage());
		}
	}

	@Override
	protected boolean shouldNotFilter(HttpServletRequest request) {
		String path = request.getRequestURI();
		return path.startsWith("/swagger-ui") || path.startsWith("/v3/api-docs") || path.startsWith("/swagger-ui.html")
				|| path.startsWith("/swagger-resources") || path.startsWith("/webjars");
	}

	private void sendError(HttpServletResponse response, HttpStatus status, String message) throws IOException {

		response.setStatus(status.value());
		response.setContentType("application/json");

		response.getWriter().write("""
				{
				"timestamp": "%s",
				"status": %d,
				"error": "%s",
				"message": "%s"
				}
				""".formatted(java.time.LocalDateTime.now(), status.value(), status.getReasonPhrase(), message));
	}

}
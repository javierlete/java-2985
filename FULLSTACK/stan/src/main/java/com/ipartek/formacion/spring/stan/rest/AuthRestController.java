package com.ipartek.formacion.spring.stan.rest;

import java.util.Map;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ipartek.formacion.spring.stan.servicios.JwtService;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor

@RestController
@RequestMapping("/api/v2/auth")
public class AuthRestController {
	private final AuthenticationConfiguration authenticationConfiguration;
	private final JwtService jwtService;

	@PostMapping("/token")
	public Map<String, String> token(@RequestBody Map<String, String> request) {

		String username = request.get("username");
		String password = request.get("password");

		AuthenticationManager authenticationManager = authenticationConfiguration.getAuthenticationManager();
		Authentication authentication = authenticationManager
				.authenticate(new UsernamePasswordAuthenticationToken(username, password));

		String token = jwtService.generateToken(authentication.getName());

		return Map.of("token", token);
	}
}
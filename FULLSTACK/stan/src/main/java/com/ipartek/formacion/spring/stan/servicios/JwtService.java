package com.ipartek.formacion.spring.stan.servicios;

import org.springframework.security.core.Authentication;

public interface JwtService {

	String generateToken(Authentication authentication);

}
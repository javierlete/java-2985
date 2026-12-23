package com.ipartek.formacion.spring.iparflota.servicios;

import org.springframework.security.core.Authentication;

public interface JwtService {

	String generateToken(Authentication authentication);

}
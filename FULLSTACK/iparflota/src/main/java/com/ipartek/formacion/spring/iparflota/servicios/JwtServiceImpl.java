package com.ipartek.formacion.spring.iparflota.servicios;

import java.time.Instant;
import java.util.List;

import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.JwsHeader;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.stereotype.Service;

import com.ipartek.formacion.spring.iparflota.config.UsuarioLogin;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor

@Service
public class JwtServiceImpl implements JwtService {
	private final JwtEncoder jwtEncoder;

	@Override
	public String generateToken(Authentication authentication) {

		Instant now = Instant.now();
		List<String> authorities = authentication.getAuthorities().stream().map(authority -> authority.getAuthority())
				.toList();

		UsuarioLogin usuarioLogin = (UsuarioLogin) authentication.getPrincipal();
		
		JwtClaimsSet claims = JwtClaimsSet.builder().issuer("stan").subject(authentication.getName())
				.claim("authorities", authorities)
				.claim("id", usuarioLogin.getId())
				.claim("nombre", usuarioLogin.getNombre()).issuedAt(now)
				.expiresAt(now.plusSeconds(3600)).build();

		JwsHeader header = JwsHeader.with(MacAlgorithm.HS256).build();

		return jwtEncoder.encode(JwtEncoderParameters.from(header, claims)).getTokenValue();
	}
}

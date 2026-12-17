package com.ipartek.formacion.spring.stan.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.LogoutConfigurer;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationConverter;
import org.springframework.security.oauth2.server.resource.authentication.JwtGrantedAuthoritiesConverter;
import org.springframework.security.web.SecurityFilterChain;

import com.ipartek.formacion.spring.stan.entidades.Usuario;
import com.ipartek.formacion.spring.stan.repositorios.UsuarioRepository;

@Configuration
@EnableWebSecurity
class WebSecurityConfig {
	// AUTENTICACIÓN
	@Bean
	UserDetailsService userDetailsService(UsuarioRepository usuarioRepository) {
		return email -> {
			Usuario usuario = usuarioRepository.findByEmail(email)
					.orElseThrow(() -> new UsernameNotFoundException(email));
			// @formatter:off
			return UsuarioLogin.builder()
					.id(usuario.getId())
					.nombre(usuario.getNombre())
					.email(usuario.getEmail())
					.password(usuario.getPassword())
					.rol(usuario.getRol())
					.build();
			// @formatter:on
		};
	}

	// AUTORIZACIÓN
	@Bean
	SecurityFilterChain securityFilterChain(HttpSecurity http) {
		// @formatter:off
		http
			.csrf(csrf -> csrf.disable())
//	        .sessionManagement(session ->
//	            session.sessionCreationPolicy(
//	                SessionCreationPolicy.STATELESS
//	            )
//	        )
			.authorizeHttpRequests((requests) -> requests
				.requestMatchers("/admin/**").hasRole("ADMINISTRADOR")
				.requestMatchers("/api/v2/auth/**").permitAll()
				.requestMatchers("/api/v2/admin/**").hasRole("ADMINISTRADOR")
				.requestMatchers("/api/**").authenticated()
				.anyRequest().permitAll()
			)
		    .oauth2ResourceServer(oauth2 ->
	            	oauth2.jwt(jwt -> jwt.jwtAuthenticationConverter(jwtAuthenticationConverter()))
		    )
			.formLogin((form) -> form
				.loginPage("/login")
				.permitAll()
			)
			.logout(LogoutConfigurer::permitAll);
		// @formatter:on

		return http.build();
	}

	private JwtAuthenticationConverter jwtAuthenticationConverter() {
		JwtGrantedAuthoritiesConverter authoritiesConverter = new JwtGrantedAuthoritiesConverter();
		authoritiesConverter.setAuthoritiesClaimName("authorities");
		authoritiesConverter.setAuthorityPrefix("");

		JwtAuthenticationConverter authenticationConverter = new JwtAuthenticationConverter();
		authenticationConverter.setJwtGrantedAuthoritiesConverter(authoritiesConverter);

		return authenticationConverter;
	}

}
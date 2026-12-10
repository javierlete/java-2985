package com.ipartek.formacion.spring.stan.config;

import java.util.Collection;
import java.util.List;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import com.ipartek.formacion.spring.stan.entidades.Usuario;

import lombok.AllArgsConstructor;
import lombok.SuperBuilder;

@AllArgsConstructor
@SuperBuilder
public class UsuarioLogin extends Usuario implements UserDetails {

	private static final long serialVersionUID = -8252326634533782474L;

	@Override
	public Collection<? extends GrantedAuthority> getAuthorities() {
		return List.of(() -> getRol().getNombre());
	}

	@Override
	public String getUsername() {
		return getEmail();
	}
	
	@Override
	public boolean isEnabled() {
		return getActivo();
	}

}

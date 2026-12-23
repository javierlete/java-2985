package com.ipartek.formacion.spring.iparflota.config;

import java.util.Collection;
import java.util.List;

import org.jspecify.annotations.Nullable;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import com.ipartek.formacion.spring.iparflota.entidades.Usuario;

import lombok.AllArgsConstructor;
import lombok.SuperBuilder;

@AllArgsConstructor
@SuperBuilder
public class UsuarioLogin extends Usuario implements UserDetails {

	private static final long serialVersionUID = -8252326634533782474L;

	@Override
	public Collection<? extends GrantedAuthority> getAuthorities() {
		Collection<GrantedAuthority> roles = List.of(new GrantedAuthority() {
			
			@Override
			public @Nullable String getAuthority() {
				return "ROLE_" + getRol().getNombre();
			}
			
			@Override
			public String toString() {
				return getAuthority();
			}
		});
		
		System.out.println(roles);
		
		return roles;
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

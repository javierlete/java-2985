package com.ipartek.formacion.spring.iparflota.rest;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ipartek.formacion.spring.iparflota.entidades.Venta;
import com.ipartek.formacion.spring.iparflota.servicios.UsuarioService;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor

@RestController
@RequestMapping("/api/v1/usuarios")
public class UsuarioRestController {
	private final UsuarioService usuarioService;

	@PostMapping("vehiculos/{id}/comprar")
	public Venta comprar(@PathVariable Long id, @AuthenticationPrincipal Jwt principal) {
		return usuarioService.vender(id, Long.parseLong(principal.getClaimAsString("id")));
	}
	
	@GetMapping("ventas/{id}")
	public Venta ventas(@PathVariable Long id) {
		return usuarioService.ventaPorId(id); 
	}
}

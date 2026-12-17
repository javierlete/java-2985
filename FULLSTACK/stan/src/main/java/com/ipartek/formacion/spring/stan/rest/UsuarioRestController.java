package com.ipartek.formacion.spring.stan.rest;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import com.ipartek.formacion.spring.stan.entidades.Juego;
import com.ipartek.formacion.spring.stan.repositorios.UsuarioRepository;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor

@RestController
@RequestMapping("/api/v2/usuarios")
public class UsuarioRestController {
	private final UsuarioRepository usuarioRepository;

	@GetMapping("{id}/juegos")
	public Iterable<Juego> obtenerJuegosPorUsuario(@PathVariable(name = "id") Long idUsuario) {
		System.out.println("USUARIO: " + idUsuario);

		if(!usuarioRepository.existsById(idUsuario)) {
			throw new ResponseStatusException(HttpStatus.NOT_FOUND);
		}
		
		Iterable<Juego> juegos = usuarioRepository.buscarJuegosDelUsuarioPorId(idUsuario);

		System.out.println("JUEGOS: " + juegos);

		return juegos;
	}
}

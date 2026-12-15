package com.ipartek.formacion.spring.stan.rest.admin;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ipartek.formacion.spring.stan.entidades.Juego;
import com.ipartek.formacion.spring.stan.repositorios.JuegoRepository;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor

@RestController
@RequestMapping("/api/v2/admin/juegos")
public class AdminJuegoRestController {
	private final JuegoRepository juegoRepository;

	@GetMapping
	public Page<Juego> get(@RequestParam(defaultValue = "1") int pagina,
	        @RequestParam(defaultValue = "20") int tamanio) {
		return juegoRepository.findAll(PageRequest.of(pagina - 1, tamanio));
	}
	
	@DeleteMapping("{id}")
	public void delete(@PathVariable Long id) {
		juegoRepository.deleteById(id);
	}
}

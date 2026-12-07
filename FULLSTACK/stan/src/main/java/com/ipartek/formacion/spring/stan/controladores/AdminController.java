package com.ipartek.formacion.spring.stan.controladores;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.ipartek.formacion.spring.stan.repositorios.JuegoRepository;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor

@Controller
@RequestMapping("/admin")
public class AdminController {
	private final JuegoRepository juegoRepository;
	
	@GetMapping
	public String index(Model modelo) {
		modelo.addAttribute("juegos", juegoRepository.findAll());
		return "admin/index";
	}
}

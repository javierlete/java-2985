package com.ipartek.formacion.spring.stan.controladores;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.ipartek.formacion.spring.stan.repositorios.JuegoRepository;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor

@Controller
@RequestMapping("/")
public class IndexController {
	private final JuegoRepository juegoRepository;
	
	@GetMapping
	public String index(Model modelo) {
		modelo.addAttribute("juegos", juegoRepository.findAll());
		return "index";
	}
	
	@GetMapping("login")
	public String login() {
		return "login";
	}
}

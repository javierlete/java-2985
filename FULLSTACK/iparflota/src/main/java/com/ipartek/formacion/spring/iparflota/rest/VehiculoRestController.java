package com.ipartek.formacion.spring.iparflota.rest;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ipartek.formacion.spring.iparflota.entidades.Vehiculo;
import com.ipartek.formacion.spring.iparflota.servicios.AnonimoService;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor

@RestController
@RequestMapping("/api/v1/vehiculos")
public class VehiculoRestController {
	private final AnonimoService anonimoService;
	
	@GetMapping
	public Iterable<Vehiculo> get() {
		return anonimoService.listarVehiculos(); 
	}
	
	@GetMapping("buscar/marca")
	public Iterable<Vehiculo> getPorMarca(String texto) {
		return anonimoService.listarPorMarca(texto);
	}
}

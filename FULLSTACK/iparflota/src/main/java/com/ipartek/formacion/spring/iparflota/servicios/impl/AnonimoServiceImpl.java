package com.ipartek.formacion.spring.iparflota.servicios.impl;

import org.springframework.stereotype.Service;

import com.ipartek.formacion.spring.iparflota.entidades.Vehiculo;
import com.ipartek.formacion.spring.iparflota.repositorios.VehiculoRepository;
import com.ipartek.formacion.spring.iparflota.servicios.AnonimoService;

import lombok.RequiredArgsConstructor;
import lombok.extern.java.Log;

@RequiredArgsConstructor
@Log

@Service
public class AnonimoServiceImpl implements AnonimoService {
	private final VehiculoRepository vehiculoRepository;
	
	@Override
	public Iterable<Vehiculo> listarVehiculos() {
		log.info("Se han pedido los vehículos");
		
		return vehiculoRepository.findAll();
	}

	@Override
	public Iterable<Vehiculo> listarPorMarca(String texto) {
		return vehiculoRepository.findByMarcaContains(texto);
	}

}

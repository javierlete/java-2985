package com.ipartek.formacion.spring.iparflota.servicios.impl;

import org.springframework.stereotype.Service;

import com.ipartek.formacion.spring.iparflota.entidades.Vehiculo.Estado;
import com.ipartek.formacion.spring.iparflota.entidades.Venta;
import com.ipartek.formacion.spring.iparflota.repositorios.ClienteRepository;
import com.ipartek.formacion.spring.iparflota.repositorios.VehiculoRepository;
import com.ipartek.formacion.spring.iparflota.repositorios.VentaRepository;
import com.ipartek.formacion.spring.iparflota.servicios.UsuarioService;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor

@Service
public class UsuarioServiceImpl implements UsuarioService {
	private final VehiculoRepository vehiculoRepository;
	private final ClienteRepository clienteRepository;
	private final VentaRepository ventaRepository;
	
	@Override
	public Venta vender(Long idVehiculo, Long idUsuario) {
		// TODO: Verificar si existe vehículo y cliente
		// TODO: Verificar si el vehículo YA está vendido o alquilado
		var vehiculo = vehiculoRepository.findById(idVehiculo).get();
		var cliente = clienteRepository.findByUsuarioId(idUsuario).get();
		
		vehiculo.setEstado(Estado.VENDIDO);
		
		vehiculoRepository.save(vehiculo);
		
		return ventaRepository.save(Venta.builder().vehiculo(vehiculo).cliente(cliente).build());
	}

}

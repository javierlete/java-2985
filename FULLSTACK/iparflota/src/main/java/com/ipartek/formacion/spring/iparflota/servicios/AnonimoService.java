package com.ipartek.formacion.spring.iparflota.servicios;

import com.ipartek.formacion.spring.iparflota.entidades.Vehiculo;

public interface AnonimoService {
	Iterable<Vehiculo> listarVehiculos();
	Iterable<Vehiculo> listarPorMarca(String texto);
}

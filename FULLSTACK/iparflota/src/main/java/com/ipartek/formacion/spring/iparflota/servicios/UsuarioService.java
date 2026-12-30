package com.ipartek.formacion.spring.iparflota.servicios;

import com.ipartek.formacion.spring.iparflota.entidades.Venta;

public interface UsuarioService {
	Venta vender(Long idVehiculo, Long idUsuario);
	Venta ventaPorId(Long idVenta);
}

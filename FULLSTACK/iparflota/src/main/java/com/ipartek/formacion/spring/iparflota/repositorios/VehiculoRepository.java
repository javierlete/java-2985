package com.ipartek.formacion.spring.iparflota.repositorios;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import com.ipartek.formacion.spring.iparflota.entidades.Vehiculo;

@RepositoryRestResource(path = "vehiculos", collectionResourceRel = "vehiculos")
public interface VehiculoRepository extends JpaRepository<Vehiculo, Long> {

	Iterable<Vehiculo> findByMarcaContains(String texto);
	
}

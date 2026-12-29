package com.ipartek.formacion.spring.iparflota.repositorios;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import com.ipartek.formacion.spring.iparflota.entidades.Venta;

@RepositoryRestResource(path = "ventas", collectionResourceRel = "ventas")
public interface VentaRepository extends JpaRepository<Venta, Long>{

}

package com.ipartek.formacion.spring.iparflota.repositorios;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import com.ipartek.formacion.spring.iparflota.entidades.Cliente;

@RepositoryRestResource(path="clientes", collectionResourceRel = "clientes")
public interface ClienteRepository extends JpaRepository<Cliente, Long>{
	Optional<Cliente> findByUsuarioId(Long id);
}

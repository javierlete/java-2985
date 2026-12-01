package com.ipartek.formacion.spring.stan.repositorios;

import org.springframework.data.repository.CrudRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import com.ipartek.formacion.spring.stan.entidades.Genero;

@RepositoryRestResource(path = "generos", collectionResourceRel = "generos")
public interface GeneroRepository extends CrudRepository<Genero, Long> {
	
}

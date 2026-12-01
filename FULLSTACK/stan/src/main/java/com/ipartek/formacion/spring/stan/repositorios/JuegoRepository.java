package com.ipartek.formacion.spring.stan.repositorios;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.springframework.data.rest.core.annotation.RestResource;

import com.ipartek.formacion.spring.stan.entidades.Juego;

@RepositoryRestResource(path = "juegos", collectionResourceRel = "juegos")
public interface JuegoRepository extends CrudRepository<Juego, Long>, PagingAndSortingRepository<Juego, Long> {
	Iterable<Juego> findByNombreContains(String nombre);
	
	@RestResource(path = "findByNombreContainsPaginado", rel = "findByNombreContainsPaginado")
	Page<Juego> findByNombreContains(String nombre, Pageable pageable);
	
	Page<Juego> findByGenerosId(Long generoId, Pageable pageable);
}

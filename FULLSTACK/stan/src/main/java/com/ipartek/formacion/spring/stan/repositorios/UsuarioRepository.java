package com.ipartek.formacion.spring.stan.repositorios;

import java.util.Optional;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import com.ipartek.formacion.spring.stan.entidades.Juego;
import com.ipartek.formacion.spring.stan.entidades.Usuario;

@RepositoryRestResource(path="usuarios", collectionResourceRel = "usuarios")
public interface UsuarioRepository extends CrudRepository<Usuario, Long> {
	@Query("from Usuario u join fetch u.rol")
	Iterable<Usuario> buscarTodos();
	
	Optional<Usuario> findByEmail(String email);

	@Query("select j from Usuario u join u.juegos j where u.id = :idUsuario")
	Iterable<Juego> buscarJuegosDelUsuarioPorId(Long idUsuario);
}

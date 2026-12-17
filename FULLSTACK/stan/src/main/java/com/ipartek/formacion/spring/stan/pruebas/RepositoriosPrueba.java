package com.ipartek.formacion.spring.stan.pruebas;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;

import org.springframework.boot.CommandLineRunner;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.stereotype.Component;

import com.ipartek.formacion.spring.stan.entidades.Genero;
import com.ipartek.formacion.spring.stan.entidades.Juego;
import com.ipartek.formacion.spring.stan.entidades.Rol;
import com.ipartek.formacion.spring.stan.entidades.Usuario;
import com.ipartek.formacion.spring.stan.repositorios.GeneroRepository;
import com.ipartek.formacion.spring.stan.repositorios.JuegoRepository;
import com.ipartek.formacion.spring.stan.repositorios.RolRepository;
import com.ipartek.formacion.spring.stan.repositorios.UsuarioRepository;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor

@Component
public class RepositoriosPrueba implements CommandLineRunner {
	private final RolRepository rolRepository;
	private final UsuarioRepository usuarioRepository;
	private final JuegoRepository juegoRepository;
	private final GeneroRepository generoRepository;

	@Override
	public void run(String... args) throws Exception {
		Rol admin = Rol.builder().nombre("ADMINISTRADOR").build();
		Rol user = Rol.builder().nombre("USUARIO").build();
		Rol escritor = Rol.builder().nombre("ESCRITOR").build();

		rolRepository.saveAll(List.of(admin, user, escritor));

		Usuario javier = Usuario.builder().email("javier@email.net").nombre("Javier").password("{noop}javier")
				.rol(admin).build();
		usuarioRepository.save(javier);

		Usuario miguel = Usuario.builder().email("miguel@email.net").nombre("Miguel").password("{noop}miguel")
				.rol(escritor).build();
		usuarioRepository.save(miguel);

		Usuario pepe = Usuario.builder().email("pepe@email.net").nombre("Pepe").password("{noop}pepe")
				.rol(Rol.builder().id(2L).build()).build();
		usuarioRepository.save(pepe);

		for (int i = 1; i <= 10; i++) {
			usuarioRepository.save(Usuario.builder().email("usuario" + i + "@email.net").nombre("Usuario Usuariez " + i)
					.password("{noop}usuario" + i).rol(user).build());
		}

		System.out.println("MOSTRANDO USUARIOS");

		for (Usuario usuario : usuarioRepository.buscarTodos()) { // .findAll()) {
			System.out.println(usuario);
		}

		System.out.println(usuarioRepository.findByEmail("usuario3@email.net"));

		for (int i = 1; i <= 10; i++) {
			generoRepository.save(Genero.builder().nombre("genero" + i).build());
		}

		for (int i = 1; i <= 100; i++) {
			Set<Genero> generos = new HashSet<>();

			generos.add(Genero.builder().id(new Random().nextLong(1, 10)).build());
			generos.add(Genero.builder().id(new Random().nextLong(1, 10)).build());

			juegoRepository
					.save(Juego.builder().nombre("juego" + i).precio(new BigDecimal(i % 10)).generos(generos).build());
		}

		Page<Juego> pagina = juegoRepository.findAll(PageRequest.of(2, 10, Direction.DESC, "precio"));

		for (Juego juego : pagina) {
			System.out.println(juego);
		}

		Page<Juego> paginaGenero = juegoRepository.findByGenerosId(3L, PageRequest.of(0, 10, Direction.DESC, "precio"));

		for (Juego juego : paginaGenero) {
			System.out.println(juego);
		}

		pepe.getJuegos().add(Juego.builder().id(5L).build());
		pepe.getJuegos().add(Juego.builder().id(30L).build());
		pepe.getJuegos().add(Juego.builder().id(75L).build());

		usuarioRepository.save(pepe);

		for (Juego juego : usuarioRepository.buscarJuegosDelUsuarioPorId(pepe.getId())) {
			System.out.println(juego);
		}
	}

}

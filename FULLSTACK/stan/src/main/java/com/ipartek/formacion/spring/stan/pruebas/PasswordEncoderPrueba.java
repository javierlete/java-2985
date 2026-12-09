package com.ipartek.formacion.spring.stan.pruebas;

import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class PasswordEncoderPrueba implements CommandLineRunner {
	
	private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder(17);
	
	@Override
	public void run(String... args) throws Exception {
		String passwordSinEncriptar = "contraseña";
		
		String passwordBCrypt = passwordEncoder.encode(passwordSinEncriptar);
		
		System.out.printf("%s: %s\n", passwordSinEncriptar, passwordBCrypt);
		
		String passwordBCrypt2 = passwordEncoder.encode(passwordSinEncriptar);

		System.out.printf("%s: %s\n", passwordSinEncriptar, passwordBCrypt2);
		
		System.out.println(passwordEncoder.matches(passwordSinEncriptar, passwordBCrypt2));
	}

}

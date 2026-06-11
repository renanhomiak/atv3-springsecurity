package com.homiak.ex09;

import com.homiak.ex09.models.ProjetoModel;
import com.homiak.ex09.repository.ProjetoRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootApplication
public class Ex09Application {

	public static void main(String[] args) {
		SpringApplication.run(
				Ex09Application.class,
				args);
	}

	@Bean
	CommandLineRunner init(
			ProjetoRepository repository,
			PasswordEncoder encoder) {

		return args -> {

			if (repository.findByUsername("admin")
					.isEmpty()) {

				ProjetoModel user = new ProjetoModel();

				user.setNome("admin");

				repository.save(user);
			}
		};
	}
}


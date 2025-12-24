package com.challenge.literalura;

import com.challenge.literalura.principal.Principal;
import com.challenge.literalura.repositorio.IAutoresRepository;
import com.challenge.literalura.repositorio.ILibrosRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class LiteraluraApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(LiteraluraApplication.class, args);
	}

    @Autowired
    private ILibrosRepository librosRepository;
    @Autowired
    private IAutoresRepository autoresRepository;

    @Override
    public void run(String... args) throws Exception {
        Principal principal = new Principal(librosRepository, autoresRepository);
        principal.menuDeLaAplicacion();
    }
}

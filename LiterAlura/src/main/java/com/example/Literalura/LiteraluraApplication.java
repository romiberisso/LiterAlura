package com.example.Literalura;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import com.example.Literalura.registro.AutorRepository;
import com.example.Literalura.registro.LibroRepository;

//@SpringBootApplication
//public class LiteraluraApplication {

//	public static void main(String[] args) {
//		SpringApplication.run(LiteraluraApplication.class, args);
//	}

//}
@SpringBootApplication
public class LiteraluraApplication implements CommandLineRunner {

    private final LibroRepository libroRepository;
    private final AutorRepository autorRepository;

    public LiteraluraApplication(LibroRepository libroRepository,
                                 AutorRepository autorRepository) {
        this.libroRepository = libroRepository;
        this.autorRepository = autorRepository;
    }

    public static void main(String[] args) {
        SpringApplication.run(LiteraluraApplication.class, args);
    }

    @Override
    public void run(String... args) {
        Principal principal = new Principal(libroRepository, autorRepository);
        principal.muestraMenu();
    }
}

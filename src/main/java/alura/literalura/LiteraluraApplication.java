package alura.literalura;

import alura.literalura.libro.Libro;
import alura.literalura.libro.LibroRepositorio;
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
	LibroRepositorio repositorio;

	@Override
	public void run(String... args) throws Exception {
		Main main = new Main(repositorio);
		main.showMenu();
	}
}

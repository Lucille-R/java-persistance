package football;

import football.data.PlayerRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class FootballJpaApplication implements CommandLineRunner {

	private final PlayerRepository playerRepository;

	// Spring crée le repository, et le donne au constructeur
	public FootballJpaApplication(PlayerRepository playerRepository) {
		this.playerRepository = playerRepository;
	}

	public static void main(String[] args) {
		SpringApplication.run(FootballJpaApplication.class, args);
	}

	// Appelée par Spring une fois l'application démarrée : c'est le main de J10
	@Override
	public void run(String... args) {
		System.out.println("=== Football ===");
		System.out.println(playerRepository.count() + " joueurs en base");
	}

}

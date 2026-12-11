package football;

import football.data.PlayerRepository;
import football.model.Player;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.domain.Sort;

import java.util.List;
import java.util.Optional;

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

		// NB DE JOUEURS EN BASE
		System.out.println(playerRepository.count() + " joueurs en base");
		System.out.println();

		// LISTE DES JOUEURS EN BASE
		List<Player> players = playerRepository.findAll(Sort.by("id")); // sort.by => tri par "id" (remplace ORDER BY qui n'est pas présent dans findAll)
		System.out.println("Joueurs en base :");
		for (Player player : players) {
			System.out.println(player.describe());
		}
		System.out.println();

		// JOUEUR TROUVÉ (OU NON) PAR SON ID
		int searchedId = 13;
		System.out.println("--- Joueur #" + searchedId + " ---");
		Optional<Player> player = playerRepository.findById(searchedId);
		if (player.isPresent()) {
			System.out.println(player.get().describe());
		} else {
			System.out.println("Aucun joueur #" + searchedId);
		}
		System.out.println();

		// LISTE DES JOUEURS SELON LEUR POSITION
		String searchedPosition = "goalkeeper";
		System.out.println("--- Joueur(s) de position : " + searchedPosition + " ---");
		List<Player> playersInPosition = playerRepository.findByPositionOrderByIdAsc(searchedPosition);
		if (playersInPosition.isEmpty()) {
			System.out.println("Aucun joueur avec la position " + searchedPosition);
		} else {
			for (Player playerInPosition : playersInPosition) {
				System.out.println(playerInPosition.describe());
			}
		}
		System.out.println();

		// LISTE DES JOUEURS SELON LEUR NOM
		String searchedName = "N'Diaye";
		System.out.println("--- Joueur(s) dont le nom est : " + searchedName + " ---");
		List<Player> playersCalled =playerRepository.findByLastNameOrderByIdAsc(searchedName);
		if (playersCalled.isEmpty()) {
			System.out.println("Aucun joueur avec le nom : " + searchedName);
		} else {
			for (Player playerCalled : playersCalled) {
				System.out.println(playerCalled.describe());
			}
		}
		System.out.println();
	}
}

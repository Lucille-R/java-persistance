package football.data;

import football.model.Player;
import org.springframework.data.jpa.repository.JpaRepository;

// Le repository des joueurs : il remplace le PlayerDao de J10.
// Spring Data écrit la classe, Hibernate écrit le SQL.
public interface PlayerRepository extends JpaRepository<Player, Integer> {
}

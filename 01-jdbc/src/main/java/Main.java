import data.PlayerDao;
import model.Player;

import java.sql.SQLException;
import java.util.List;

/**
 * Point d'entrée du projet Football.
 * Une règle : aucune requête SQL ici. Le SQL est porté par les DAO, dans data.
 * Le main appelle juste les méthodes des DAO et affiche le résultat.
 */
public class Main {

    private static final PlayerDao playerDao = new PlayerDao();

    public static void main(String[] args) {
        System.out.println("=== Football ===");

        try {
            int playerCount = playerDao.count();
            System.out.println(playerCount + " joueurs en base");

            List<Player> players = playerDao.findAll();
            for (Player player : players) {
                System.out.println(player.describe());
            }
            System.out.println();

            int searchedId = 13;
            Player player = playerDao.findById(searchedId);
            System.out.println("--- Joueur " + searchedId + " ---");
            if (player != null) {
                System.out.println(player.describe());
            } else {
                System.out.println("Aucun joueur avec l'id " + searchedId);
            }
            System.out.println();

            String searchedPosition = "defender";
            List<Player> playersInPosition = playerDao.findByPosition(searchedPosition);
            System.out.println("--- Joueurs de position : " + searchedPosition + " ---");
            if (playersInPosition.isEmpty()) {
                System.out.println("Aucun joueur avec la position : " + searchedPosition);
            } else {
                for (Player playerOfPosition : playersInPosition) {
                    System.out.println(playerOfPosition.describe());
                }
            }
            System.out.println();

            String searchedName = "N'Diaye";
            List<Player> playersCalled = playerDao.findByName(searchedName);
            System.out.println("--- Joueur(s) dont le nom est : " + searchedName + " ---");
            if (playersCalled.isEmpty()) {
                System.out.println("Aucun joueur dont le nom est : " + searchedName);
            } else {
                for (Player playerCalled : playersCalled) {
                    System.out.println(playerCalled.describe());
                }
            }
            System.out.println();

            Player newcomer = new Player(0, "Petit", "Inès", "forward", 22, 19, 6);
            System.out.println("--- Mercato ---");
            System.out.println("insert : " + playerDao.insert(newcomer));
            System.out.println(playerDao.count() + " joueurs en base");
            System.out.println();

        } catch (SQLException e) {
            System.out.println("La base n'a pas répondu : " + e.getMessage());
        }
    }
}

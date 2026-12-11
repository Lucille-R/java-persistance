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
            // NB DE JOUEURS EN BASE
            int playerCount = playerDao.count();
            System.out.println(playerCount + " joueurs en base");

            // LISTE DES JOUEURS EN BASE
            List<Player> players = playerDao.findAll();
            for (Player player : players) {
                System.out.println(player.describe());
            }
            System.out.println();

            // JOUEUR TROUVÉ (OU NON) PAR SON ID
            int searchedId = 13;
            Player player = playerDao.findById(searchedId);
            System.out.println("--- Joueur #" + searchedId + " ---");
            if (player != null) {
                System.out.println(player.describe());
            } else {
                System.out.println("Aucun joueur avec l'id #" + searchedId);
            }
            System.out.println();

            // LISTE DES JOUEURS SELON LEUR POSITION
            String searchedPosition = "defender";
            List<Player> playersInPosition = playerDao.findByPosition(searchedPosition);
            System.out.println("--- Joueurs de position : " + searchedPosition + " ---");
            if (playersInPosition.isEmpty()) {
                System.out.println("Aucun joueur avec la position : " + searchedPosition);
            } else {
                for (Player playerInPosition : playersInPosition) {
                    System.out.println(playerInPosition.describe());
                }
            }
            System.out.println();

            // LISTE DES JOUEURS SELON LEUR NOM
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

            // INSERTION D'UN NOUVEAU JOUEUR EN BASE
            Player newcomer = new Player(0, "Petit", "Inès", "forward", 22, 19, 6);
            System.out.println("--- Mercato ---");
            System.out.println("insert : " + playerDao.insert(newcomer));
            System.out.println(playerDao.count() + " joueurs en base");
            System.out.println();

            // MODIFICATION D'UN JOUEUR
            int transferredId = 35;
            int newTeamId = 6;
            Player transferredPlayer = playerDao.findById(transferredId);
            System.out.println("--- Transfert ---");
            if (transferredPlayer != null) {
                System.out.println("Avant transfert : " + transferredPlayer.describe());
                transferredPlayer.setTeamId(newTeamId);
                boolean updated = playerDao.update(transferredPlayer);
                if (updated) {
                    System.out.println("Après transfert : " + playerDao.findById(transferredId).describe());
                } else {
                    System.out.println("La base n'a pas été modifiée : aucun joueur avec l'id #" + transferredId);
                }
            } else {
                System.out.println("Aucun joueur avec l'id #" + transferredId);
            }
            System.out.println();

            // MODIFICATION D'UN JOUEUR INEXISTANT
            int unknownId = 9999;
            System.out.println("--- Modification d'un joueur inexistant ---");
            Player unknownPlayer = new Player(unknownId, "Zidane", "Zinedine", "midfielder", 52, 10, null);
            if (!playerDao.update(unknownPlayer)) {
                System.out.println("Aucun joueur ne porte l'id #" + unknownId + ", la base n'a pas été modifiée.");
            }
            System.out.println();

            // SUPPRESSION D'UN JOUEUR PAR SON ID
            int departedId = 30;
            System.out.println("--- Suppression ---");
            boolean deleted = playerDao.delete(departedId);
            if (deleted) {
                System.out.println("Joueur #" + departedId + " supprimé");
            } else {
                System.out.println("Aucun joueur avec l'id #" + departedId + ", rien n'a été supprimé.");
            }
            // Vérification en relisant la base
            if (playerDao.findById(departedId) == null) {
                System.out.println("Vérification : aucun joueur avec l'id #" + departedId + " en base.");
            }
            System.out.println(playerDao.count() + " joueurs en base");
            System.out.println();

            // SUPPRESSION D'UN JOUEUR INEXISTANT
            int unknownDeletedId = 9999;
            System.out.println("--- Suppression d'un joueur inexistant ---");
            if (!playerDao.delete(unknownDeletedId)) {
                System.out.println("Aucun joueur ne porte l'id #" + unknownDeletedId + ", rien n'a été supprimé.");
            }
            System.out.println();

            // CLUB INEXISTANT
            int unknownTeamId = 42;
            System.out.println("--- Club inexistant ---");
            Player playerNewTeam = new Player(0, "Zidane", "Zinedine", "midfielder", 52, 10, unknownTeamId);
            try {
                System.out.println("insert : " + playerDao.insert(playerNewTeam));
            } catch (SQLException e) {
                System.out.println("La base a refusé l'ajout : " + e.getMessage());
            }
            System.out.println(playerDao.count() + " joueurs en base.");

        } catch (SQLException e) {
            System.out.println("La base n'a pas répondu : " + e.getMessage());
        }
    }
}

import data.PlayerDao;
import java.sql.SQLException;

/**
 * Point d'entrée du projet Football.
 *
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
        } catch (SQLException e) {
            System.out.println("La base n'a pas répondu : " + e.getMessage());
        }
    }
}

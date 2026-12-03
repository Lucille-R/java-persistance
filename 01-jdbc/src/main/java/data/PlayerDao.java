package data;

import model.Player;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * Le DAO des joueurs : tout le SQL de la table player est ici, et uniquement ici.
 */
public class PlayerDao {

    /**
     * Compte les joueurs de la table player.
     */
    public int count() throws SQLException {
        String sql = "SELECT count(*) AS nb_player FROM player";
        
        try (Connection connection = Database.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            try (ResultSet resultSet = statement.executeQuery()) {
                resultSet.next();
                return resultSet.getInt("nb_player");
            }
        }
    }

    /**
     * Fourni : range la ligne courante du ResultSet dans un Player.
     * Une colonne, un champ : last_name en SQL, lastName en Java.
     */
    private Player readPlayer(ResultSet resultSet) throws SQLException {
        return new Player(
                resultSet.getInt("id"),
                resultSet.getString("last_name"),
                resultSet.getString("first_name"),
                resultSet.getString("position"),
                resultSet.getInt("age"),
                resultSet.getInt("shirt_number"),
                resultSet.getObject("team_id", Integer.class)); // null si pas de club
    }
}

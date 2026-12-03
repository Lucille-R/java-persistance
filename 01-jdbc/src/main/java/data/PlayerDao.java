package data;

import model.Player;

import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * Le DAO des joueurs : tout le SQL de la table player est ici, et uniquement ici.
 *
 * Aucune opération n'est encore écrite : elles sont toutes à vous, à commencer par
 * count(), à la fiche 0. Le fonctionnement d'un PreparedStatement est expliqué dans le
 * README de ce dossier.
 */
public class PlayerDao {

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

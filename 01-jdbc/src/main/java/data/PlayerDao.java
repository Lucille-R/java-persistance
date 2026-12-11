package data;

import model.Player;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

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
     * Rend tous les joueurs, triés par id.
     */
    public List<Player> findAll() throws SQLException {
        String sql = "SELECT id, last_name, first_name, position, age, shirt_number, team_id FROM player ORDER BY id";

        try (Connection connection = Database.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            try (ResultSet resultSet = statement.executeQuery()) {
                List<Player> players = new ArrayList<>();
                while (resultSet.next()) {
                    players.add(readPlayer(resultSet));
                }
                return players;
            }
        }
    }

    /**
     * Rend un joueur, trouvé par son id.
     */
    public Player findById(int id) throws SQLException {
        String sql = "SELECT id, last_name, first_name, position, age, shirt_number, team_id FROM player WHERE id = ?";

        try (Connection connection = Database.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, id);

            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    return readPlayer(resultSet);
                }
                return null;
            }
        }
    }

    /**
     * Rend les joueurs, trouvés selon leur position.
     */
    public List<Player> findByPosition(String position) throws SQLException {
        String sql = "SELECT id, last_name, first_name, position, age, shirt_number, team_id FROM player WHERE position = ? ORDER BY id";

        try (Connection connection = Database.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, position);

            try (ResultSet resultSet = statement.executeQuery()) {
                List<Player> players = new ArrayList<>();
                while (resultSet.next()) {
                    players.add(readPlayer(resultSet));
                }
                return players;
            }
        }
    }

    /**
     * Rend les joueurs portant ce nom.
     */
    public List<Player> findByName(String lastName) throws SQLException {
        String sql = "SELECT id, last_name, first_name, position, age, shirt_number, team_id FROM player WHERE last_name = ? ORDER BY id";

        try (Connection connection = Database.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, lastName);

            try (ResultSet resultSet = statement.executeQuery()) {
                List<Player> players = new ArrayList<>();
                while (resultSet.next()) {
                    players.add(readPlayer(resultSet));
                }
                return players;
            }
        }
    }

    /**
     * Ajoute un joueur dans la base.
     * Rend true si la ligne a bien été ajoutée.
     */
    public boolean insert(Player player) throws SQLException {
        String sql = "INSERT INTO player "
                    + "(last_name, first_name, position, age, shirt_number, team_id) "
                    + "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection connection = Database.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, player.getLastName());
            statement.setString(2, player.getFirstName());
            statement.setString(3, player.getPosition());
            statement.setInt(4, player.getAge());
            statement.setInt(5, player.getShirtNumber());
            statement.setObject(6, player.getTeamId(), Types.INTEGER); // accepte null

            return statement.executeUpdate() == 1;
        }
    }

    /**
     * Modifie un joueur de la base, trouvé par son id.
     * Rend true si la ligne a bien été modifiée.
     */
    public boolean update(Player player) throws SQLException {
        String sql = "UPDATE player "
                    + "SET last_name = ?, first_name = ?, position = ?, age = ?, shirt_number = ?, team_id = ? "
                    + "WHERE id = ?";

        try (Connection connection = Database.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, player.getLastName());
            statement.setString(2, player.getFirstName());
            statement.setString(3, player.getPosition());
            statement.setInt(4, player.getAge());
            statement.setInt(5, player.getShirtNumber());
            statement.setObject(6, player.getTeamId(), Types.INTEGER);
            statement.setInt(7, player.getId());

            return statement.executeUpdate() == 1;
        }
    }

    /**
     * Supprime un joueur de la base, trouvé par son id.
     * Rend true si la ligne a bien été supprimée.
     */
    public boolean delete(int id) throws SQLException {
        String sql = "DELETE FROM player WHERE id = ?";

        try (Connection connection = Database.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, id);

            return statement.executeUpdate() == 1;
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

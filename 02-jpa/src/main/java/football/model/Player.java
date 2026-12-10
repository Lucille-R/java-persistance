package football.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

// Un joueur : une ligne de la table player.
// Toujours aucun SQL ici.
@Entity
public class Player {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // l'id, c'est la base qui le donne
    private Integer id;

    private String lastName;
    private String firstName;
    private String position;
    private int age;
    private int shirtNumber;
    private Integer teamId; // Integer, pas int : un joueur peut n'avoir aucun club (null)

    // CONSTRUCTEUR pour Hibernate : il crée un Player vide, puis remplit ses champs
    protected Player() {
    }

    // CONSTRUCTEUR pour nous : un nouveau joueur, sans id, puisque c'est la base qui le donnera
    public Player(String lastName, String firstName, String position, int age, int shirtNumber, Integer teamId) {
        this.lastName = lastName;
        this.firstName = firstName;
        this.position = position;
        this.age = age;
        this.shirtNumber = shirtNumber;
        this.teamId = teamId;
    }

    public Integer getId() {
        return id;
    }

    public String getLastName() {
        return lastName;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getPosition() {
        return position;
    }

    public int getAge() {
        return age;
    }

    public int getShirtNumber() {
        return shirtNumber;
    }

    public Integer getTeamId() {
        return teamId;
    }

    // Le joueur, en une ligne lisible
    public String describe() {
        String team = teamId == null ? "sans club" : "club " + teamId;
        return "#" + id + " " + firstName + " " + lastName + ", " + position + ", "
                + age + " ans, maillot " + shirtNumber + ", " + team;
    }
}

package model;

// Un joueur : une ligne de la table player. Aucun SQL ici.
public class Player {
    private final int id;
    private final String lastName;
    private final String firstName;
    private final String position;
    private final int age;
    private final int shirtNumber;
    private Integer teamId; // Integer, pas int : un joueur peut n'avoir aucun club (null)

    public Player(int id, String lastName, String firstName, String position,
                  int age, int shirtNumber, Integer teamId) {
        this.id = id;
        this.lastName = lastName;
        this.firstName = firstName;
        this.position = position;
        this.age = age;
        this.shirtNumber = shirtNumber;
        this.teamId = teamId;
    }

    public int getId() {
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

    public void setTeamId(Integer teamId) {
        this.teamId = teamId;
    }

    // Le joueur, en une ligne lisible
    public String describe() {
        String team = teamId == null ? "sans club" : "club " + teamId;
        return "#" + id + " " + firstName + " " + lastName + ", " + position + ", "
                + age + " ans, maillot " + shirtNumber + ", " + team;
    }
}

public class team {
    String name;
    int score;

    team(String teamName, int teamScore) {
        name = teamName;
        score = teamScore;
    }

    void showScore() {
        System.out.println(name + ": " + score + " points");
    }
}
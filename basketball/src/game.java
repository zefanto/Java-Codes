public class game {
    static String gameName = "Basketball Game";
    static int gamesPlayed = 0;
    static void addPoints(team t, int points) {
        t.score = t.score + points;
    }
    static void findWinner(team team1, team team2) {
        gamesPlayed++;
        if (team1.score > team2.score) {
            System.out.println("Winner: " + team1.name);
        } else if (team2.score > team1.score) {
            System.out.println("Winner: " + team2.name);
        } else {
            System.out.println("It's a tie");
        }
    }
}
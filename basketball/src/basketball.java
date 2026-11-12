import java.util.Scanner;

public class basketball {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println(game.gameName);

        System.out.print("Enter name of team 1: ");
        String name1 = input.nextLine();
        System.out.print("Enter name of team 2: ");
        String name2 = input.nextLine();

        team team1 = new team(name1, 0);
        team team2 = new team(name2, 0);

        for (int quarter = 1; quarter <= 4; quarter++) {
            System.out.print("Quarter " + quarter + " points for " + team1.name + ": ");
            game.addPoints(team1, input.nextInt());
            System.out.print("Quarter " + quarter + " points for " + team2.name + ": ");
            game.addPoints(team2, input.nextInt());
        }

        System.out.println("\n--- FINAL SCOREBOARD ---");
        team1.showScore();
        team2.showScore();
        game.findWinner(team1, team2);
    }
}
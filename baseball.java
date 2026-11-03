import java.util.Scanner;

public class baseball {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter team 1 name: ");
        String team1 = input.nextLine();

        System.out.print("Enter team 2 name: ");
        String team2 = input.nextLine();

        int team1total = 0;
        int team2total = 0;

        for (int inning = 1; inning <= 2; inning++) {
            System.out.print("Enter " + team1 + " runs for inning " + inning + ": ");
            int runs1 = input.nextInt();
            team1total = team1total + runs1;

            System.out.print("Enter " + team2 + " runs for inning " + inning + ": ");
            int runs2 = input.nextInt();
            team2total = team2total + runs2;
        }

        System.out.println(team1 + " total: " + team1total);
        System.out.println(team2 + " total: " + team2total);
        double team1average = (double) team1total / 2;
        double team2average = (double) team2total / 2;

        int winningmargin = Math.abs(team1total - team2total);
        boolean tie = (team1total == team2total);
        if (tie) {
            System.out.println("the game is a tie");
        } else if (team1total > team2total) {
            System.out.println(team1 + " wins");
        } else {
            System.out.println(team2 + " wins");
        }

        System.out.print("\n==========SCOREBOARD==========\n");
        System.out.println(team1 + "\t VS \t" + team2);
        System.out.println("The winning margin is " + winningmargin);
        System.out.println("The " + team1 + " avearge is " + team1average + " and the " + team2 + " average is " + team2average );
        System.out.println("Total for team 1: " + team1total);
        System.out.println("Total for team 2: " + team2total);




    }

}
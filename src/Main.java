// This program generates random match results and counts home wins, away wins, and draws.
import java.util.Random;

public class Main {
    public static void main(String[] args) {

        String[] towns = {"Banbridge","Ballymena","Belfast",
                "Newry","Coleraine","Enniskillen","Lurgan","Portadown"};
        Random random = new Random();

        // Variables to count match outcomes
        int homeWins = 0; int awayWins = 0; int draws = 0;

        // Loop through the towns array two at a time. Each loop iteration represents one match
        for (int i = 0; i < towns.length; i += 2) {
            int homeScore = random.nextInt(10); // Generate a random score for the home team
            int awayScore = random.nextInt(10); // Generate a random score for the away team

            // Display the match result
            System.out.println(towns[i] + " " + homeScore + " " + towns[i + 1] + " " + awayScore);

            // Decide the match outcome
            if (homeScore > awayScore) {
                homeWins++;          // Home team wins
            } else if (homeScore < awayScore) {
                awayWins++;          // Away team wins
            } else {
                draws++;             // Match is a draw
            }
        }

        // Display the final summary of results
        System.out.println("Homes " + homeWins + ", Draws " + draws + ", Aways " + awayWins);
    }
}

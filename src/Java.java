// This program stores town names in an array and generates random sporting results between pairs of towns.
import java.util.Random;

public class Java {

    public static void main(String[] args) {
        // 1) Define an array to store the names of 8 towns. The array can be accessed using an index (0–7)
        String[] towns = {"Banbridge","Ballymena","Belfast","Newry","Coleraine",
                "Enniskillen","Lurgan","Portadown"};

        // 2) Create a Random object to generate random scores
        Random random = new Random();

        // 3) Generate and display results for each pair of towns

        // Match 1: towns[0] vs towns[1]
        int scoreA = random.nextInt(10); // nextInt(10) generates a number between 0 and 9
        int scoreB = random.nextInt(10);
        System.out.println(towns[0] + " " + scoreA + " " + towns[1] + " " + scoreB);

        // Match 2: towns[2] vs towns[3]
        int scoreC = random.nextInt(10);
        int scoreD = random.nextInt(10);
        System.out.println(towns[2] + " " + scoreC + " " + towns[3] + " " + scoreD);

        // Match 3: towns[4] vs towns[5]
        int scoreE = random.nextInt(10);
        int scoreF = random.nextInt(10);
        System.out.println(towns[4] + " " + scoreE + " " + towns[5] + " " + scoreF);

        // Match 4: towns[6] vs towns[7]
        int scoreG = random.nextInt(10);
        int scoreH = random.nextInt(10);
        System.out.println(towns[6] + " " + scoreG + " " + towns[7] + " " + scoreH);
    }
}

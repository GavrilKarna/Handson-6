import java.util.ArrayList;
import java.util.Scanner;

public class CodeWarriorsChampionship2025 {
    private static ArrayList<String> teamNames = new ArrayList<>();
    private static ArrayList<ArrayList<Integer>> teamScores = new ArrayList<>();

    public static void main(String[] args) {
        System.out.println("=== CODEWARRIORS CHAMPIONSHIP 2025 ===");
        inputTournamentData();

    }
    public static void inputTournamentData() {
        Scanner input = new Scanner(System.in);
        int jumlahTim = 0;

        while (true) {
            System.out.print("Enter number of teams (3-10): ");
            try {
                jumlahTim = Integer.parseInt(input.nextLine());
                if (jumlahTim >= 3 && jumlahTim <= 10) {
                    break;
                } else {
                    System.out.println("Invalid! Must be between 3-10.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid! Must be between 3-10.");
            }
        }

        for (int i = 0; i < jumlahTim; i++) {
            System.out.println("\n--- Team " + (i + 1) + " ---");

            System.out.print("Team name: ");
            String namaTim = input.nextLine();
            teamNames.add(namaTim);

            ArrayList<Integer> skorTim = new ArrayList<>();

            System.out.println("Enter 5 match scores (0-100):");
            for (int j = 0; j < 5; j++) {
                int skor;
                while (true) {
                    System.out.print("Match " + (j + 1) + ": ");
                    try {
                        skor = Integer.parseInt(input.nextLine());
                        if (skor >= 0 && skor <= 100) {
                            skorTim.add(skor);
                            break;
                        } else {
                            System.out.println("Invalid! Score must be between 0-100!");
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid! Enter a number between 0-100.");
                    }
                }
            }

            teamScores.add(skorTim);
        }
    }
}
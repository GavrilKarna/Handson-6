import java.util.ArrayList;
import java.util.Scanner;
import java.util.Collections;

public class CodeWarriorsChampionship2025 {
    private static ArrayList<String> teamNames = new ArrayList<>();
    private static ArrayList<ArrayList<Integer>> teamScores = new ArrayList<>();

    public static void main(String[] args) {

        System.out.println("=== CODEWARRIORS CHAMPIONSHIP 2025 ===");
        inputTournamentData();
        System.out.println("\n=== TOURNAMENT STATISTICS ===\n");
        for (int i = 0; i < teamNames.size(); i++) {
            String teamName = teamNames.get(i);
            ArrayList<Integer> scoresList = teamScores.get(i);

            double[] scores = new double[scoresList.size()];
            for (int j = 0; j < scoresList.size(); j++) {
                scores[j] = scoresList.get(j);
            }

            String result = calculateTeamStats(teamName, scores);
            System.out.println(result);

            double nextPrediction = predictNextScore(scores);
            System.out.println("Prediksi tren skor (berdasarkan perubahan): " + nextPrediction + "\n");
        }
        determineWinners();
        specialAwards();
    }

    // A. Input Data Turnamen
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

    // B. Analisis Statistik Tim
    public static String calculateTeamStats(String teamName, double[] scores) {
        double total = 0;
        double highest = scores[0];
        double lowest = scores[0];

        for (int i = 0; i < scores.length; i++) {
            double score = scores[i];
            total += score;
            if (score > highest) highest = score;
            if (score < lowest) lowest = score;
        }

        double average = total / scores.length;

        String performance;
        if (average >= 85) {
            performance = "OUTSTANDING";
        } else if (average >= 70) {
            performance = "EXCELLENT";
        } else if (average >= 60) {
            performance = "GOOD";
        } else {
            performance = "NEEDS IMPROVEMENT";
        }

        double range = highest - lowest;
        String consistency;
        if (range <= 15) {
            consistency = "HIGHLY CONSISTENT";
        } else if (range <= 30) {
            consistency = "CONSISTENT";
        } else {
            consistency = "INCONSISTENT";
        }

        double predictedNext = average * 1.05;
        if (predictedNext > 100) predictedNext = 100;

        String result = String.format(
                "Team: %s\n" +
                        "Average Score: %.2f\n" +
                        "Highest: %.0f | Lowest: %.0f\n" +
                        "Performance: %s\n" +
                        "Consistency: %s (Range: %.0f)\n" +
                        "Predicted Next Score: %.2f\n",
                teamName, average, highest, lowest, performance, consistency, range, predictedNext
        );

        return result;
    }

    // C. Penentuan Pemenang & Ranking
    public static void determineWinners() {
        ArrayList<Integer> totalScores = new ArrayList<>();
        ArrayList<Double> avgScores = new ArrayList<>();

        for (ArrayList<Integer> scores : teamScores) {
            int total = 0;
            for (int s : scores) total += s;
            double avg = (double) total / scores.size();
            totalScores.add(total);
            avgScores.add(avg);
        }

        ArrayList<Integer> indices = new ArrayList<>();
        for (int i = 0; i < teamNames.size(); i++) indices.add(i);

        Collections.sort(indices, (a, b) -> totalScores.get(b) - totalScores.get(a));

        System.out.println("\n=== FINAL RANKINGS ===");

        for (int i = 0; i < Math.min(3, indices.size()); i++) {
            int idx = indices.get(i);
            String name = teamNames.get(idx);
            int total = totalScores.get(idx);
            double avg = avgScores.get(idx);

            if (i == 0)
                System.out.printf("🥇 Champion: %s - Total: %d - Average: %.2f%n", name, total, avg);
            else if (i == 1)
                System.out.printf("🥈 Runner Up: %s - Total: %d - Average: %.2f%n", name, total, avg);
            else if (i == 2)
                System.out.printf("🥉 Third Place: %s - Total: %d - Average: %.2f%n", name, total, avg);
        }
    }

    // D. Penghargaan Khusus (20 poin)
    public static void specialAwards() {
        System.out.println("\n=== SPECIAL AWARDS ===");

        String mostImprovedTeam = "";
        int maxImprovement = 0;

        String comebackKing = "";
        String consistencyMaster = "";
        int minRange = Integer.MAX_VALUE;

        for (int i = 0; i < teamNames.size(); i++) {
            ArrayList<Integer> scores = teamScores.get(i);
            String team = teamNames.get(i);

            int improvement = scores.get(scores.size() - 1) - scores.get(0);
            if (improvement > maxImprovement && improvement > 0) {
                maxImprovement = improvement;
                mostImprovedTeam = team;
            }

            int minFirst3 = Math.min(scores.get(0), Math.min(scores.get(1), scores.get(2)));
            int maxLast2 = Math.max(scores.get(scores.size() - 1), scores.get(scores.size() - 2));

            if (minFirst3 == getGlobalMin(0, 3) && maxLast2 == getGlobalMax(scores.size() - 2, scores.size())) {
                comebackKing = team;
            }

            int minScore = Collections.min(scores);
            int maxScore = Collections.max(scores);
            int range = maxScore - minScore;
            if (range < minRange) {
                minRange = range;
                consistencyMaster = team;
            }
        }

        System.out.println("🏆 Most Improved Team: " + mostImprovedTeam + " (+" + maxImprovement + " points)");
        System.out.println("⚡ Comeback King: " + (comebackKing.isEmpty() ? "-" : comebackKing));
        System.out.println("🎯 Consistency Master: " + consistencyMaster + " (Range: " + minRange + ")");
    }

    private static int getGlobalMin(int start, int end) {
        int min = Integer.MAX_VALUE;
        for (ArrayList<Integer> scores : teamScores) {
            for (int i = start; i < end && i < scores.size(); i++) {
                if (scores.get(i) < min) min = scores.get(i);
            }
        }
        return min;
    }

    private static int getGlobalMax(int start, int end) {
        int max = Integer.MIN_VALUE;
        for (ArrayList<Integer> scores : teamScores) {
            for (int i = start; i < end && i < scores.size(); i++) {
                if (scores.get(i) > max) max = scores.get(i);
            }
        }
        return max;
    }

    // E. BONUS: Prediksi Skor Berikutnya (15 poin)
    public static double predictNextScore(double[] scores) {
        if (scores == null || scores.length == 0) {
            return 0;
        } else if (scores.length == 1) {
            return scores[0];
        }

        double totalChange = 0;
        for (int i = 1; i < scores.length; i++) {
            totalChange += (scores[i] - scores[i - 1]);
        }

        double avgChange = totalChange / (scores.length - 1);
        double prediction = scores[scores.length - 1] + avgChange;

        if (prediction < 0) prediction = 0;
        if (prediction > 100) prediction = 100;

        prediction = Math.round(prediction * 100.0) / 100.0;

        return prediction;
    }
}

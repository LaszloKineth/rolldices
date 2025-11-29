/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package kinela.rolldices;

/**
 *
 * @author kinela
 */
import java.io.FileWriter;
import java.io.IOException;
import java.util.Random;

public class RollDices {

    public static void main(String[] args) {
        int[] rolls = rollDice(100);  // roll 50 times
        
        saveRollsToCSV(rolls, "dice_results.csv");       // CSV #1
        saveCategorizedToCSV(rolls, "dice_stats.csv");   // CSV #2
    }

    // ---- 1. Roll dice ----
    public static int[] rollDice(int numberOfRolls) {
        Random random = new Random();
        int[] results = new int[numberOfRolls];

        for (int i = 0; i < numberOfRolls; i++) {
            results[i] = random.nextInt(6) + 1;
        }
        return results;
    }

    // ---- 2. Save rolls to CSV ----
    public static void saveRollsToCSV(int[] rolls, String filename) {
        try (FileWriter writer = new FileWriter(filename)) {

            writer.write("RollNumber,Value\n");

            for (int i = 0; i < rolls.length; i++) {
                writer.write((i + 1) + "," + rolls[i] + "\n");
            }

            System.out.println("Saved rolls to " + filename);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // ---- 3. Categorize results and save to another CSV ----
    public static void saveCategorizedToCSV(int[] rolls, String filename) {

        int[] counts = new int[6]; // index 0→1, 1→2, ..., 5→6

        // count occurrences
        for (int roll : rolls) {
            counts[roll - 1]++;
        }

        // save to CSV
        try (FileWriter writer = new FileWriter(filename)) {

            writer.write("DiceValue,Count\n");

            for (int i = 0; i < counts.length; i++) {
                writer.write((i + 1) + "," + counts[i] + "\n");
            }

            System.out.println("Saved categorized results to " + filename);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

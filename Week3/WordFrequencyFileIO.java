import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;

public class WordFrequencyFileIO {
    public static void main(String[] args) {
        String inputFile = "input.txt";
        String outputFile = "word_frequency.txt";
        Map<String, Integer> frequency = new LinkedHashMap<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(inputFile))) {
            String line;

            while ((line = reader.readLine()) != null) {
                String[] words = line.toLowerCase().split("[^a-z0-9]+");

                for (String word : words) {
                    if (!word.isEmpty()) {
                        frequency.put(word, frequency.getOrDefault(word, 0) + 1);
                    }
                }
            }

            try (BufferedWriter writer = new BufferedWriter(new FileWriter(outputFile))) {
                writer.write("Word Frequency Report");
                writer.newLine();
                writer.write("---------------------");
                writer.newLine();

                for (Map.Entry<String, Integer> entry : frequency.entrySet()) {
                    String result = entry.getKey() + " : " + entry.getValue();
                    writer.write(result);
                    writer.newLine();
                    System.out.println(result);
                }
            }

            System.out.println("Frequency report saved to " + outputFile);
        } catch (IOException e) {
            System.out.println("File error: " + e.getMessage());
            System.out.println("Make sure input.txt exists in the current folder.");
        }
    }
}

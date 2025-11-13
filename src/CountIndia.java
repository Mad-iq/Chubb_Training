import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class CountIndia {

    public static void main(String[] args) {
        String filePath = "C:\\chubb_workspace\\FileHandling\\src\\input.txt";
        int totalOccurrences = countWords(filePath, "india");
        System.out.println("Total occurrences: " + totalOccurrences);
    }
    
    public static int countWords(String filePath, String targetWord) {
        int count = 0;

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;

            while ((line = reader.readLine()) != null) {
                String[] words = line.split("\\s+");
                for (String w : words) {
                    if (w.equalsIgnoreCase(targetWord)) {
                        count++;
                    }
                }
            }

        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }

        return count;
    }
}

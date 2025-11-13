import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Arrays;

public class CountIndiaFP {

    public static void main(String[] args) {
        Path filePath = Paths.get("C:\\chubb_workspace\\FileHandling\\src\\input.txt"); 
            long totCount = 0; 
            try {
				for (String line : Files.readAllLines(filePath)) {
				    long lineCnt = Arrays.stream(line.split("\\s+")) 
				                           .filter(word -> word.equalsIgnoreCase("india"))
				                           .count(); 

				    totCount += lineCnt;
				}
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}

            System.out.println("Total occurrences:"+ totCount);

    }
}

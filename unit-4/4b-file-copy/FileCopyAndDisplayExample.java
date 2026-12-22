import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;

public class FileCopyAndDisplayExample {
    public static void main(String[] args) {
        String sourceFile = "source.txt";
        String destinationFile = "destination.txt";

        // Copy the content from source.txt to destination.txt
        try (FileInputStream fis = new FileInputStream(sourceFile);
             FileOutputStream fos = new FileOutputStream(destinationFile)) {
            byte[] buffer = new byte[4096]; // copy in blocks, not one byte at a time
            int count;
            while ((count = fis.read(buffer)) != -1) {
                fos.write(buffer, 0, count);
            }
            System.out.println("File copied successfully!");
        } catch (FileNotFoundException e) {
            System.out.println("Could not open the file: " + e.getMessage());
            System.out.println("Run this program from the folder that contains " + sourceFile + ".");
            return; // Fixed: do not go on to display an old destination.txt
        } catch (IOException e) {
            System.out.println("Copy failed: " + e.getMessage());
            return;
        }

        // Display the copied data from destination.txt
        // Fixed: read as UTF-8 text, so characters longer than one byte display correctly
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(
                new FileInputStream(destinationFile), StandardCharsets.UTF_8))) {
            System.out.println("Copied data from " + destinationFile + ":");
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            System.out.println("Could not read " + destinationFile + ": " + e.getMessage());
        }
    }
}

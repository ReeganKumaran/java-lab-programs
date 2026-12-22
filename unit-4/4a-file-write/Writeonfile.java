import java.io.*;

public class Writeonfile {
    public static void main(String arg[]) {
        // Opening the file for writing.
        // try-with-resources closes the file even if something goes wrong.
        // Fixed: the manual used curly quotes, which do not compile
        try (PrintWriter out = new PrintWriter(new FileWriter("sample.txt"))) {
            // writing text on the file
            out.println("Welcome to File handling");
            // PrintWriter does not throw exceptions, so errors have to be checked for
            if (out.checkError()) {
                System.out.println("Could not write to sample.txt");
                return;
            }
        } catch (IOException e) {
            System.out.println("Could not open sample.txt for writing: " + e.getMessage());
            return;
        }
        System.out.println("sample.txt written successfully!");

        // Added: read sample.txt back and display it, as the exercise title asks
        try (BufferedReader br = new BufferedReader(new FileReader("sample.txt"))) {
            String line;
            System.out.println("Contents of sample.txt:");
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            System.out.println("Could not read sample.txt: " + e.getMessage());
        }
    }
}

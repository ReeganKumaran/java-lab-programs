import java.util.NoSuchElementException;
import java.util.Scanner;

public class LoopExamples {
    public static void main(String[] args) {
        try (Scanner s = new Scanner(System.in)) {
            // 1. FOR LOOP: Print numbers 1 to 5
            System.out.println("Using for loop:");
            for (int i = 1; i <= 5; i++) {
                System.out.print(i + " ");
            }
            System.out.println("\n");

            // 2. WHILE LOOP: Sum of first n numbers
            int n = readPositive(s, "Enter a number to find sum using while loop: ");
            // long, because the sum no longer fits in an int once n reaches 65536
            long sum = 0, i = 1;
            while (i <= n) {
                sum += i;
                i++;
            }
            System.out.println("Sum of 1 to " + n + " = " + sum + "\n");

            // 3. DO-WHILE LOOP: Keep asking until password is correct
            String password;
            do {
                System.out.print("Enter password (hint: java): ");
                password = s.next();
                if (!password.equals("java")) {
                    System.out.println("Wrong password, try again.");
                }
            } while (!password.equals("java"));
            System.out.println("Access Granted!\n");

            // 4. ENHANCED FOR LOOP: Print array elements
            int[] marks = {90, 85, 78, 92, 88};
            System.out.println("Student Marks:");
            for (int mark : marks) {
                System.out.println(mark);
            }
        } catch (NoSuchElementException e) {
            System.out.println("\nInput ended before the program finished.");
        }
    }

    // Keeps asking until a whole number of 1 or more is entered
    static int readPositive(Scanner s, String prompt) {
        while (true) {
            System.out.print(prompt);
            if (s.hasNextInt()) {
                int value = s.nextInt();
                if (value >= 1)
                    return value;
            } else {
                s.next(); // drop the invalid value
            }
            System.out.println("Please enter a whole number from 1 to " + Integer.MAX_VALUE + ".");
        }
    }
}

import java.util.NoSuchElementException;
import java.util.Scanner;

public class Transpose {
    static final int MAX_SIZE = 1000;

    public static void main(String[] args) {
        try (Scanner s = new Scanner(System.in)) {
            int r = readSize(s, "Enter the number of rows: ");
            int c = readSize(s, "Enter the number of columns: ");
            int[][] A = readMatrix(s, "the matrix", r, c);

            System.out.println("\nOriginal Matrix (" + r + " x " + c + "):");
            printMatrix(A);

            // Fixed: the transpose has c rows and r columns,
            // so non-square matrices no longer go out of bounds.
            int[][] T = new int[c][r];
            for (int i = 0; i < c; i++)
                for (int j = 0; j < r; j++)
                    T[i][j] = A[j][i];

            System.out.println("\nTranspose of Matrix (" + c + " x " + r + "):");
            printMatrix(T);
        } catch (NoSuchElementException e) {
            System.out.println("\nInput ended before all values were entered.");
        }
    }

    // Keeps asking until a whole number from 1 to MAX_SIZE is entered
    static int readSize(Scanner s, String prompt) {
        while (true) {
            System.out.print(prompt);
            if (s.hasNextInt()) {
                int size = s.nextInt();
                if (size >= 1 && size <= MAX_SIZE)
                    return size;
            } else {
                skipLine(s);
            }
            System.out.println("Please enter a whole number from 1 to " + MAX_SIZE + ".");
        }
    }

    static int[][] readMatrix(Scanner s, String name, int rows, int cols) {
        int[][] m = new int[rows][cols];
        System.out.println("\nEnter elements for " + name + " (" + rows + " x " + cols + "), row by row:");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                while (!s.hasNextInt()) {
                    System.out.println("'" + skipLine(s) + "' is not a valid whole number. Continue from row "
                            + (i + 1) + ", column " + (j + 1) + ":");
                }
                m[i][j] = s.nextInt();
            }
        }
        return m;
    }

    // Drops the invalid value and the rest of its line, so later values do not shift position
    static String skipLine(Scanner s) {
        String invalid = s.next();
        if (s.hasNextLine())
            s.nextLine();
        return invalid;
    }

    // Prints the matrix with its columns lined up
    static void printMatrix(int[][] m) {
        int width = 1;
        for (int[] row : m)
            for (int value : row)
                width = Math.max(width, String.valueOf(value).length());

        for (int[] row : m) {
            for (int value : row)
                System.out.printf("%" + width + "d ", value);
            System.out.println();
        }
    }
}

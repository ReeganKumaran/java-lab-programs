import java.util.NoSuchElementException;
import java.util.Scanner;

public class MatrixAddition {
    static final int MAX_SIZE = 1000;

    public static void main(String[] args) {
        try (Scanner s = new Scanner(System.in)) {
            int r = readSize(s, "Enter the number of rows: ");
            int c = readSize(s, "Enter the number of columns: ");

            int[][] A = readMatrix(s, "the first matrix", r, c);
            int[][] B = readMatrix(s, "the second matrix", r, c);

            // long, so that adding two large int values does not overflow
            long[][] sum = new long[r][c];
            for (int i = 0; i < r; i++)
                for (int j = 0; j < c; j++)
                    sum[i][j] = (long) A[i][j] + B[i][j];

            System.out.println("\nSum of the matrices:");
            printMatrix(sum);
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
    static void printMatrix(long[][] m) {
        int width = 1;
        for (long[] row : m)
            for (long value : row)
                width = Math.max(width, String.valueOf(value).length());

        for (long[] row : m) {
            for (long value : row)
                System.out.printf("%" + width + "d ", value);
            System.out.println();
        }
    }
}

import java.util.NoSuchElementException;
import java.util.Scanner;

public class matrixmultiplication {
    static final int MAX_SIZE = 1000;

    public static void main(String args[]) {
        try (Scanner s = new Scanner(System.in)) {
            int row1 = readSize(s, "Enter number of rows in first matrix: ");
            int col1 = readSize(s, "Enter number of columns in first matrix: ");
            int row2 = readSize(s, "Enter number of rows in second matrix: ");
            int col2 = readSize(s, "Enter number of columns in second matrix: ");

            if (col1 != row2) {
                System.out.println("Matrix multiplication is not possible: the first matrix has " + col1
                        + " column(s) but the second has " + row2 + " row(s). These must be equal.");
                return;
            }

            int[][] A = readMatrix(s, "matrix A", row1, col1);
            int[][] B = readMatrix(s, "matrix B", row2, col2);

            // long, so that products of large int values do not overflow
            long[][] C = new long[row1][col2];
            for (int i = 0; i < row1; i++)
                for (int j = 0; j < col2; j++)
                    for (int k = 0; k < col1; k++)
                        C[i][j] += (long) A[i][k] * B[k][j];

            System.out.println("\nMatrix multiplication is:");
            printMatrix(C);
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
        System.out.println("\nEnter values for " + name + " (" + rows + " x " + cols + "), row by row:");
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

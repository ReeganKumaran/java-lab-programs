import java.util.NoSuchElementException;
import java.util.Scanner;

class Cabservice {
    static final int MAX_DISTANCE = 10000;

    String taxino, name;
    int d, amt;

    Cabservice() {
        taxino = " ";
        name = " ";
        d = 0;
        amt = 0;
    }

    void input(Scanner in) {
        taxino = readText(in, "Enter taxi number: ");
        name = readText(in, "Enter name of the passenger: ");
        d = readDistance(in, "Enter distance travelled (km): ");
    }

    // Keeps asking until something other than spaces is entered
    static String readText(Scanner in, String prompt) {
        while (true) {
            System.out.print(prompt);
            String text = in.nextLine().trim();
            if (!text.isEmpty())
                return text;
            System.out.println("This cannot be empty.");
        }
    }

    // Keeps asking until a whole number from 0 to MAX_DISTANCE is entered
    static int readDistance(Scanner in, String prompt) {
        while (true) {
            System.out.print(prompt);
            if (in.hasNextInt()) {
                int distance = in.nextInt();
                if (distance >= 0 && distance <= MAX_DISTANCE)
                    return distance;
            } else {
                in.next(); // drop the invalid value
            }
            System.out.println("Please enter a whole number from 0 to " + MAX_DISTANCE + ".");
        }
    }

    void calculate() {
        if (d <= 1)
            amt = 25;
        else if (d <= 5)
            amt = d * 30;
        else if (d <= 10)
            amt = d * 35;
        else if (d <= 20)
            amt = d * 40;
        else
            amt = d * 45;
    }

    void display() {
        // Columns grow with the text, so long names do not push the bill out of line
        int w1 = Math.max("Taxi No".length(), taxino.length());
        int w2 = Math.max("Name".length(), name.length());
        String columns = "%-" + w1 + "s  %-" + w2 + "s  %12s  %16s%n";
        System.out.println();
        System.out.printf(columns, "Taxi No", "Name", "Distance(km)", "Bill Amount(Rs.)");
        System.out.printf(columns, taxino, name, d, amt);
    }

    public static void main(String args[]) {
        Cabservice ob = new Cabservice();
        try (Scanner in = new Scanner(System.in)) {
            ob.input(in);
        } catch (NoSuchElementException e) {
            System.out.println("\nInput ended before all details were entered.");
            return;
        }
        ob.calculate();
        ob.display();
    }
}

import java.util.*;

public class Employee_Sal {
    String name, empno;
    int basic;
    double da, hra, pf, gs, net;

    Employee_Sal(String n, String en, int bs) {
        name = n;
        empno = en;
        basic = bs;
    }

    void compute() {
        da = basic * 30.0 / 100.0;
        hra = basic * 15.0 / 100.0;
        pf = basic * 12.0 / 100.0;
        gs = basic + da + hra;
        net = gs - pf;
    }

    void display() {
        System.out.println();
        System.out.println("Name            : " + name);
        System.out.println("Employee Number : " + empno);
        printAmount("Basic salary", basic);
        printAmount("DA (30%)", da);
        printAmount("HRA (15%)", hra);
        printAmount("Gross salary", gs);
        printAmount("PF (12%)", pf);
        printAmount("Net salary", net);
    }

    static void printAmount(String label, double amount) {
        System.out.printf("%-15s : Rs. %.2f%n", label, amount);
    }

    // Keeps asking until something other than spaces is entered
    static String readName(Scanner in) {
        while (true) {
            System.out.print("Enter Employee's Name: ");
            String name = in.nextLine().trim();
            if (!name.isEmpty())
                return name;
            System.out.println("The name cannot be empty.");
        }
    }

    // Keeps asking until a whole number of 1 or more is entered
    static int readSalary(Scanner in) {
        while (true) {
            System.out.print("Enter Basic salary (Rs.): ");
            if (in.hasNextInt()) {
                int salary = in.nextInt();
                if (salary >= 1)
                    return salary;
            } else {
                in.next(); // drop the invalid value
            }
            System.out.println("Please enter a whole number from 1 to " + Integer.MAX_VALUE + ".");
        }
    }

    public static void main(String args[]) {
        try (Scanner in = new Scanner(System.in)) {
            String nm = readName(in);
            System.out.print("Enter Employee No: ");
            String enm = in.next();
            int bsal = readSalary(in);
            Employee_Sal ob = new Employee_Sal(nm, enm, bsal);
            ob.compute();
            ob.display();
        } catch (NoSuchElementException e) {
            System.out.println("\nInput ended before all details were entered.");
        }
    }
}

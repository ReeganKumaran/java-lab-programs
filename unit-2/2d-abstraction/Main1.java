import java.util.NoSuchElementException;
import java.util.Scanner;

// Abstract class Calculator
abstract class Calculator {
    double number1, number2;

    public Calculator(double number1, double number2) {
        this.number1 = number1;
        this.number2 = number2;
    }

    // Abstract method for calculation
    abstract double calculate();
}

class Addition extends Calculator {
    public Addition(double number1, double number2) {
        super(number1, number2);
    }

    @Override
    double calculate() {
        return number1 + number2;
    }
}

class Subtraction extends Calculator {
    public Subtraction(double number1, double number2) {
        super(number1, number2);
    }

    @Override
    double calculate() {
        return number1 - number2;
    }
}

class Multiplication extends Calculator {
    public Multiplication(double number1, double number2) {
        super(number1, number2);
    }

    @Override
    double calculate() {
        return number1 * number2;
    }
}

class Division extends Calculator {
    public Division(double number1, double number2) {
        super(number1, number2);
    }

    @Override
    double calculate() {
        if (number2 == 0) {
            throw new ArithmeticException("Division by zero");
        }
        return number1 / number2;
    }
}

public class Main1 {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            double num1 = readNumber(scanner, "Enter first number: ");
            double num2 = readNumber(scanner, "Enter second number: ");
            char operation = readOperation(scanner);

            Calculator calculator = createCalculator(operation, num1, num2);
            System.out.println("Result: " + num1 + " " + operation + " " + num2
                    + " = " + calculator.calculate());
        } catch (ArithmeticException e) {
            // Fixed: only the error is shown, not "Result: NaN" after it
            System.out.println("Error: " + e.getMessage());
        } catch (NoSuchElementException e) {
            System.out.println("\nInput ended before all values were entered.");
        }
    }

    // Picks the subclass; main only works with the abstract Calculator type
    static Calculator createCalculator(char operation, double num1, double num2) {
        switch (operation) {
            case '+':
                return new Addition(num1, num2);
            case '-':
                return new Subtraction(num1, num2);
            case '*':
                return new Multiplication(num1, num2);
            default:
                return new Division(num1, num2);
        }
    }

    // Keeps asking until a number is entered
    static double readNumber(Scanner scanner, String prompt) {
        System.out.print(prompt);
        while (!scanner.hasNextDouble()) {
            System.out.println("'" + scanner.next() + "' is not a number.");
            System.out.print(prompt);
        }
        return scanner.nextDouble();
    }

    // Keeps asking until one of + - * / is entered
    static char readOperation(Scanner scanner) {
        while (true) {
            System.out.print("Enter operation (+, -, *, /): ");
            String text = scanner.next();
            if (text.length() == 1 && "+-*/".contains(text)) {
                return text.charAt(0);
            }
            System.out.println("Invalid operation: " + text);
        }
    }
}

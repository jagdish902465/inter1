import java.util.Scanner;

public class I1 {
    // Methods for each operation
    public static double add(double a, double b) {
        return a + b;
    }

    public static double subtract(double a, double b) {
        return a - b;
    }

    public static double multiply(double a, double b) {
        return a * b;
    }

    public static double divide(double a, double b) {
        if (b == 0) {
            System.out.println("Error: Division by zero!");
            return 0;
        }
        return a / b;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean running = true;

        while (running) {
            // Menu
            System.out.println("\n==== Simple Calculator (with decimals) ====");
            System.out.println("1. Addition");
            System.out.println("2. Subtraction");
            System.out.println("3. Multiplication");
            System.out.println("4. Division");
            System.out.println("5. Exit");
            System.out.print("Choose an option (1-5): ");

            int choice = sc.nextInt();

            if (choice == 5) {
                running = false;
                System.out.println("Exiting... Goodbye!");
                break;
            }

            // Taking input numbers
            System.out.print("Enter first number: ");
            double num1 = sc.nextDouble();
            System.out.print("Enter second number: ");
            double num2 = sc.nextDouble();

            // Perform operation based on choice
            switch (choice) {
                case 1:
                    System.out.println("Result = " + add(num1, num2));
                    break;
                case 2:
                    System.out.println("Result = " + subtract(num1, num2));
                    break;
                case 3:
                    System.out.println("Result = " + multiply(num1, num2));
                    break;
                case 4:
                    System.out.println("Result = " + divide(num1, num2));
                    break;
                default:
                    System.out.println("Invalid choice! Please select 1-5.");
            }
        }

        sc.close();
    }
}

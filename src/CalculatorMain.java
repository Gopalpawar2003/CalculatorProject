import java.util.Scanner;

public class CalculatorMain {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Calculator calculator = new Calculator();
        int choice;

        do {
            System.out.println("\nCalculator Menu:");
            System.out.println("1. Addition");
            System.out.println("2. Subtraction");
            System.out.println("3. Multiplication");
            System.out.println("4. Division");
            System.out.println("5. Exit");
            System.out.print("Select an operation (1-5): ");

            choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter first number: ");
                    double additionNum1 = scanner.nextDouble();
                    System.out.print("Enter second number: ");
                    double additionNum2 = scanner.nextDouble();
                    System.out.println("Result of addition: " + calculator.add(additionNum1, additionNum2));
                    break;

                case 2:
                    System.out.print("Enter first number: ");
                    double subtractNum1 = scanner.nextDouble();
                    System.out.print("Enter second number: ");
                    double subtractNum2 = scanner.nextDouble();
                    System.out.println("Result of subtraction: " + calculator.subtract(subtractNum1, subtractNum2));
                    break;

                case 3:
                    System.out.print("Enter first number: ");
                    double multiplyNum1 = scanner.nextDouble();
                    System.out.print("Enter second number: ");
                    double multiplyNum2 = scanner.nextDouble();
                    System.out.println("Result of multiplication: " + calculator.multiply(multiplyNum1, multiplyNum2));
                    break;

                case 4:
                    System.out.print("Enter first number: ");
                    double divideNum1 = scanner.nextDouble();
                    System.out.print("Enter second number: ");
                    double divideNum2 = scanner.nextDouble();
                    System.out.println("Result of division: " + calculator.divide(divideNum1, divideNum2));
                    break;

                case 5:
                    System.out.println("Thank you for using the Calculator!");
                    break;

                default:
                    System.out.println("Invalid choice, please try again.");
                    break;
            }

        } while (choice != 5);

        scanner.close();
    }
}

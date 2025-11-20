import java.util.Scanner;
public class Calculator
{
     public static void main(String[] args) {
        // Create a Scanner object for user input
        Scanner scanner = new Scanner(System.in);
        double num1, num2, result;
        char operator;

        System.out.println("🚀 Simple Java Calculator 🚀");
        
        // 1. Get the first number
        System.out.print("Enter first number: ");
        // Ensure that the input is a valid double, otherwise the program might crash.
        // For simplicity here, we assume valid input.
        num1 = scanner.nextDouble();

        // 2. Get the operator
        System.out.print("Enter an operator (+, -, *, /): ");
        // Read the first character of the next input line
        operator = scanner.next().charAt(0);

        // 3. Get the second number
        System.out.print("Enter second number: ");
        num2 = scanner.nextDouble();

        // 4. Perform the calculation using a switch statement
        switch (operator) {
            case '+':
                result = num1 + num2;
                System.out.println(num1 + " + " + num2 + " = " + result);
                break;

            case '-':
                result = num1 - num2;
                System.out.println(num1 + " - " + num2 + " = " + result);
                break;

            case '*':
                result = num1 * num2;
                System.out.println(num1 + " * " + num2 + " = " + result);
                break;

            case '/':
                // Handle division by zero case
                if (num2 != 0) {
                    result = num1 / num2;
                    System.out.println(num1 + " / " + num2 + " = " + result);
                } else {
                    System.out.println("Error! Division by zero is not allowed.");
                }
                break;

            default:
                // Handle invalid operator
                System.out.println("Error! Invalid operator.");
                break;
        }

        // Close the scanner object
        scanner.close();
    }
}
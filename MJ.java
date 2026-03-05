import java.util.Scanner;

public class MJ {

    // Function to perform multiplication
    public static int performMultiplication(int number1, int number2) {
        return number1 * number2;
    }

    // Function to perform subtraction
    public static int performSubtraction(int number1, int number2) {
        return number1 - number2;
    }

    // Function to perform addition
    public static int performAddition(int number1, int number2) {
        return number1 + number2;
    }

    // Function to perform division
    public static double performDivision(int number1, int number2) {
        return (double) number1 / number2;
    }

    public static void main(String[] args) {
        Scanner inputScanner = new Scanner(System.in);
        int menuOption;

        while (true) {
            System.out.println("=== Modular Calculator ===");
            System.out.println("1. Multiplication");
            System.out.println("2. Subtraction");        
            System.out.println("3. Addition");
            System.out.println("4. Division");
            System.out.println("5. Exit");
            System.out.print("Select an option (1-5): ");
            menuOption = inputScanner.nextInt();

            if (menuOption == 5) {
                System.out.println("Program terminated. Have a great day!");
                break; // Exit the loop
            }

            if (menuOption >= 1 && menuOption <= 4) {
                System.out.print("Enter the first number: ");
                int firstNumber = inputScanner.nextInt();

                System.out.print("Enter the second number: ");
                int secondNumber = inputScanner.nextInt();

                if (menuOption == 4 && secondNumber == 0) {
                    System.out.println("Error: Division by zero is undefined.");
                } else {
                    switch (menuOption) {
                        case 1:
                            int product = performMultiplication(firstNumber, secondNumber);
                            System.out.println("Result of multiplication: " + product);
                            break;
                        case 2:
                            int difference = performSubtraction(firstNumber, secondNumber);
                            System.out.println("Result of subtraction: " + difference);
                            break;
                        case 3:
                            int sum = performAddition(firstNumber, secondNumber);
                            System.out.println("Result of addition: " + sum);
                            break;
                        case 4:
                            double quotient = performDivision(firstNumber, secondNumber);
                            System.out.println("Result of division: " + quotient);
                            break;
                    }
                }
            } else {
                System.out.println("Invalid choice! Please select a number between 1 and 5.");
            }
            System.out.println(); // For better readability
        }

        inputScanner.close();
    }
}

import java.util.Scanner;

class calculator {

    public static double addition(double a, double b) {
        return a + b;
    }

    public static double subtraction(double a, double b) {
        return a - b;
    }

    public static double multiplication(double a, double b) {
        return a * b;
    }

    public static double division(double a, double b) {
        return a / b;
    }

    public static void displayMenu() {
        System.out.println("\n------ SIMPLE CALCULATOR ------");
        System.out.println(" +  : Addition");
        System.out.println(" -  : Subtraction");
        System.out.println(" *  : Multiplication");
        System.out.println(" /  : Division");
        System.out.println("--------------------------------");
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        char choice;

        do {
            displayMenu();

            System.out.print("Enter first number: ");
            double num1 = sc.nextDouble();

            System.out.print("Enter second number: ");
            double num2 = sc.nextDouble();

            System.out.print("Enter operator (+, -, *, /): ");
            char operator = sc.next().charAt(0);

            double result = 0;
            boolean validOperation = true;

            switch (operator) {
                case '+':
                    result = addition(num1, num2);
                    break;

                case '-':
                    result = subtraction(num1, num2);
                    break;

                case '*':
                    result = multiplication(num1, num2);
                    break;

                case '/':
                    if (num2 != 0) {
                        result = division(num1, num2);
                    } else {
                        System.out.println("Error: Division by zero is not allowed.");
                        validOperation = false;
                    }
                    break;

                default:
                    System.out.println("Invalid operator entered.");
                    validOperation = false;
            }

            if (validOperation) {
                System.out.println("Result: " + result);
            }

            System.out.print("\nDo you want to perform another calculation? (y/n): ");
            choice = sc.next().charAt(0);

        } while (choice == 'y' || choice == 'Y');

        sc.close();
        System.out.println("\nCalculator program terminated.");
    }
}

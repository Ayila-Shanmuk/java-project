import java.util.Scanner;

class factorial {

    public static int readNumber(Scanner sc) {
        System.out.print("Enter a number to calculate factorial: ");
        return sc.nextInt();
    }

    public static boolean validateNumber(int number) {
        if (number < 0) {
            System.out.println("Invalid input. Factorial is not defined for negative numbers.");
            return false;
        }
        return true;
    }

    public static long factorialRecursive(int number) {

        if (number == 0 || number == 1) {
            return 1;
        }

        return number * factorialRecursive(number - 1);
    }

    public static void displayResult(int number, long result) {
        System.out.println("Factorial of " + number + " is: " + result);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        char choice;

        do {
            int number = readNumber(sc);

            boolean isValid = validateNumber(number);

            if (isValid) {
                long result = factorialRecursive(number);
                displayResult(number, result);
            }

            System.out.print("Do you want to calculate factorial for another number? (y/n): ");
            choice = sc.next().charAt(0);

        } while (choice == 'y' || choice == 'Y');

        sc.close();
        System.out.println("Program terminated successfully.");
        System.out.println("enter number");
    }
}

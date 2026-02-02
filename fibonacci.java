import java.util.Scanner;

class fibonacci {

    public static void generateFibonacci(int limit) {

        int first = 0;
        int second = 1;
        int next;

        System.out.println("Fibonacci Sequence:");

        if (limit >= 0) {
            System.out.print(first + " ");
        }

        if (limit >= 1) {
            System.out.print(second + " ");
        }

        while (true) {
            next = first + second;

            if (next > limit) {
                break;
            }

            System.out.print(next + " ");

            first = second;
            second = next;
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the upper limit: ");
        int limit = sc.nextInt();

        if (limit < 0) {
            System.out.println("Please enter a non-negative number.");
        } else {
            generateFibonacci(limit);
        }

        sc.close();
    }
}

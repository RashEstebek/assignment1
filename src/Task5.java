
import java.util.Scanner;

public class Task5 {

    // Function from Task 1
    public static int digitSum(int n, int b, int[] calls) {

        // Count function calls
        calls[0]++;

        // Base case
        if (n == 0) {
            return 0;
        }

        // Recursive call
        return (n % b) + digitSum(n / b, b, calls);
    }

    // Mystery function from Task 5
    public static void mystery(int n, int[] calls) {

        // Count function calls
        calls[0]++;

        // Base case
        if (n <= 0) {
            return;
        }

        // Print before recursive call
        System.out.print(n + " ");

        // Recursive call
        mystery(n - 2, calls);

        // Print after recursive call
        System.out.print(n + " ");
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Read x (last four digits of student ID)
        System.out.print("Enter x: ");
        int x = scanner.nextInt();

        if (x < 0) {
            System.out.println("x must be non-negative.");
            scanner.close();
            return;
        }

        // v is the last digit of x
        int v = x % 10;

        // Task 5, Part 1: digit sum in base 10
        int[] digitCalls = {0};

        int sum = digitSum(x, 10, digitCalls);

        System.out.println("\n--- Part 1: Call Stack ---");
        System.out.println("x = " + x);
        System.out.println("Digit sum = " + sum);
        System.out.println("Function calls = " + digitCalls[0]);

        // Task 5, Part 2: mystery(v + 3)
        int[] mysteryCalls = {0};

        System.out.println("\n--- Part 2: Mystery Function ---");
        System.out.print("Output: ");

        mystery(v + 3, mysteryCalls);

        System.out.println();
        System.out.println("Function calls = " + mysteryCalls[0]);

        scanner.close();
    }
}

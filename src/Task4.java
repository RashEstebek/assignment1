
import java.util.Scanner;

public class Task4 {

    // Recursive function for Fibonacci-like sequence
    public static long fibonacciLike(int n, long p, long q, int[] calls) {

        // Count every function call
        calls[0]++;

        // Base case 1
        if (n == 0) {
            return p;
        }

        // Base case 2
        if (n == 1) {
            return q;
        }

        // Recursive calls
        return fibonacciLike(n - 1, p, q, calls)
                + fibonacciLike(n - 2, p, q, calls);
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Read input from keyboard
        System.out.print("Enter p: ");
        long p = scanner.nextLong();

        System.out.print("Enter q: ");
        long q = scanner.nextLong();

        System.out.print("Enter n: ");
        int n = scanner.nextInt();

        if (n < 0) {
            System.out.println("n must be non-negative.");
            scanner.close();
            return;
        }

        // Calculate G(n) for entered values
        int[] userCalls = {0};

        long result = fibonacciLike(n, p, q, userCalls);

        System.out.println("\n--- Your input ---");
        System.out.println("G(" + n + ") = " + result);
        System.out.println("Calls: " + userCalls[0]);

        // Calculate G(20) for p = 0, q = 1
        int[] calls1 = {0};

        long result1 = fibonacciLike(20, 0, 1, calls1);

        System.out.println("\n--- G(20), p = 0, q = 1 ---");
        System.out.println("Result: " + result1);
        System.out.println("Calls: " + calls1[0]);

        // Calculate G(20) for p = 2, q = 5
        int[] calls2 = {0};

        long result2 = fibonacciLike(20, 2, 5, calls2);

        System.out.println("\n--- G(20), p = 2, q = 5 ---");
        System.out.println("Result: " + result2);
        System.out.println("Calls: " + calls2[0]);

        // Measure the number of calls for different n values

        int[] calls5 = {0};
        fibonacciLike(5, 0, 1, calls5);

        int[] calls10 = {0};
        fibonacciLike(10, 0, 1, calls10);

        int[] calls15 = {0};
        fibonacciLike(15, 0, 1, calls15);

        int[] calls20 = {0};
        fibonacciLike(20, 0, 1, calls20);

        System.out.println("\n--- Call comparison ---");

        System.out.println("n = 5, calls = " + calls5[0]);
        System.out.println("n = 10, calls = " + calls10[0]);
        System.out.println("n = 15, calls = " + calls15[0]);
        System.out.println("n = 20, calls = " + calls20[0]);

        scanner.close();
    }
}


import java.util.Scanner;

public class Task3 {

    // First function: Linear Recursion
    public static long powerLinear(int a, int n, int m, int[] calls) {

        calls[0]++;

        if (n == 0) {
            return 1 % m;
        }

        long base = Math.floorMod((long) a, (long) m);

        long previous = powerLinear(a, n - 1, m, calls);

        return (base * previous) % m;
    }


    // Second function: Fast Recursion
    public static long powerFast(int a, int n, int m, int[] calls) {

        calls[0]++;

        if (n == 0) {
            return 1 % m;
        }

        long base = Math.floorMod((long) a, (long) m);

        long half = powerFast(a, n / 2, m, calls);

        long result = (half * half) % m;

        if (n % 2 != 0) {
            result = (result * base) % m;
        }

        return result;
    }


    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a: ");
        int a = scanner.nextInt();

        System.out.print("Enter n: ");
        int n = scanner.nextInt();

        System.out.print("Enter m: ");
        int m = scanner.nextInt();

        if (n < 0 || m <= 0) {
            System.out.println("Invalid input.");
            scanner.close();
            return;
        }

        int[] calls1 = {0};
        int[] calls2 = {0};

        long result1 = powerLinear(a, n, m, calls1);
        long result2 = powerFast(a, n, m, calls2);

        System.out.println("\nLinear result: " + result1);
        System.out.println("Linear calls: " + calls1[0]);

        System.out.println("\nFast result: " + result2);
        System.out.println("Fast calls: " + calls2[0]);

        System.out.println("\n--- Call comparison ---");

        int[] testValues = {10, 100, 1000};

        for (int value : testValues) {

            int[] linearCalls = {0};
            int[] fastCalls = {0};

            powerLinear(3, value, 1000, linearCalls);
            powerFast(3, value, 1000, fastCalls);

            System.out.println("n = " + value);
            System.out.println("Linear calls: " + linearCalls[0]);
            System.out.println("Fast calls: " + fastCalls[0]);
            System.out.println();
        }

        scanner.close();
    }
}

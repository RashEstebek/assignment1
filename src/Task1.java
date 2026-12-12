
import java.util.Scanner;

public class Task1 {

    public static int digitSum(int n, int b, int[] calls) {

        // Count function calls
        calls[0]++;

        // Base Case
        if (n == 0) {
            return 0;
        }

        // Recursive Case
        return (n % b) + digitSum(n / b, b, calls);
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter your x: ");
        int x = scanner.nextInt();

        if (x < 0) {
            System.out.println("Number must be non-negative.");
            return;
        }

        // Decimal
        int[] decimalCalls = {0};

        int decimalResult = digitSum(x, 10, decimalCalls);

        // Binary
        int[] binaryCalls = {0};

        int binaryResult = digitSum(x, 2, binaryCalls);

        // Results
        System.out.println("Decimal sum: " + decimalResult);
        System.out.println("Decimal calls: " + decimalCalls[0]);

        System.out.println("Binary sum: " + binaryResult);
        System.out.println("Binary calls: " + binaryCalls[0]);

        scanner.close();
    }
}

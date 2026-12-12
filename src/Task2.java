
import java.util.Scanner;

public class Task2 {

    public static int maxArray(int[] arr, int index, int[] calls) {

        // Count function calls
        calls[0]++;

        // Base Case
        if (index == arr.length - 1) {
            return arr[index];
        }

        // Recursive Case
        int maxRest = maxArray(arr, index + 1, calls);

        return Math.max(arr[index], maxRest);
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = scanner.nextInt();

        if (n <= 0) {
            System.out.println("Array must contain at least one element.");
            return;
        }

        int[] arr = new int[n];

        System.out.println("Enter array elements:");

        for (int i = 0; i < n; i++) {
            arr[i] = scanner.nextInt();
        }

        int[] calls = {0};

        int result = maxArray(arr, 0, calls);

        System.out.println("Maximum: " + result);
        System.out.println("Function calls: " + calls[0]);

        scanner.close();
    }
}

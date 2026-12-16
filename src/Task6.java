import java.util.Scanner;

public class Task6 {

    // Recursive Tower of Hanoi function
    public static void hanoi(
            int n,
            char from,
            char auxiliary,
            char to,
            int[] calls,
            int[] moves,
            int[] disk3Moves,
            boolean printMoves) {

        // Count every function call
        calls[0]++;

        // Base case: nothing to move
        if (n == 0) {
            return;
        }

        // Step 1: Move n-1 disks to the auxiliary peg
        hanoi(n - 1, from, to, auxiliary,
                calls, moves, disk3Moves, printMoves);

        // Step 2: Move the largest disk to the destination peg
        if (printMoves) {
            System.out.println("Disk " + n + ": " + from + " -> " + to);
        }

        moves[0]++;

        // Count how many times disk number 3 moves
        if (n == 3) {
            disk3Moves[0]++;
        }

        // Step 3: Move n-1 disks from auxiliary to destination
        hanoi(n - 1, auxiliary, from, to,
                calls, moves, disk3Moves, printMoves);
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Read the number of disks
        System.out.print("Enter the number of disks (enter 4 for the task): ");
        int n = scanner.nextInt();

        if (n < 0) {
            System.out.println("Number of disks cannot be negative.");
            scanner.close();
            return;
        }

        // Calculate and print all moves
        int[] calls = {0};
        int[] moves = {0};
        int[] disk3Moves = {0};

        System.out.println("\n--- Tower of Hanoi ---");

        hanoi(n, 'A', 'B', 'C',
                calls, moves, disk3Moves, true);

        System.out.println("Total moves: " + moves[0]);
        System.out.println("Function calls: " + calls[0]);

        // Compare the number of moves for n = 1 to 6
        System.out.println("\n--- Number of moves for n = 1 to 6 ---");

        for (int i = 1; i <= 6; i++) {

            int[] currentCalls = {0};
            int[] currentMoves = {0};
            int[] currentDisk3Moves = {0};

            hanoi(i, 'A', 'B', 'C',
                    currentCalls, currentMoves,
                    currentDisk3Moves, false);

            System.out.println("n = " + i
                    + ", moves = " + currentMoves[0]);
        }

        // Calculate how many times disk 3 moves for n = 10
        int[] calls10 = {0};
        int[] moves10 = {0};
        int[] disk3Moves10 = {0};

        hanoi(10, 'A', 'B', 'C',
                calls10, moves10, disk3Moves10, false);

        System.out.println("\n--- Disk number 3 for n = 10 ---");
        System.out.println("Disk 3 moves: " + disk3Moves10[0]);

        // Formula
        System.out.println("\nFormula: 2^n - 1");

        scanner.close();
    }
}
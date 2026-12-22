import java.util.Scanner;

public class saddlePoint{
    public static void main(String[] args) {
        System.out.println("NAME: ANVESHA");
        System.out.println("COURSE: B.TECH(CSE)");
        System.out.println("SEMESTER: 04");
        System.out.println("ROLL NUMBER: 14");
        System.out.println("UNIVERSITY ROLL NUMBER: 2394023");
        Scanner scanner = new Scanner(System.in);

        // Input matrix size
        System.out.print("Enter the number of rows: ");
        int rows = scanner.nextInt();
        System.out.print("Enter the number of columns: ");
        int cols = scanner.nextInt();

        int[][] mat = new int[rows][cols];

        // Input matrix elements
        System.out.println("Enter the elements:");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                mat[i][j] = scanner.nextInt();
            }
        }

        // Step 1: Find minimum in each row
        int[] minRow = new int[rows];
        int[] minRowIndex = new int[rows]; // Stores column index of min value in each row
        for (int i = 0; i < rows; i++) {
            minRow[i] = Integer.MAX_VALUE;
            for (int j = 0; j < cols; j++) {
                if (mat[i][j] < minRow[i]) {
                    minRow[i] = mat[i][j];
                    minRowIndex[i] = j;
                }
            }
        }

        // Step 2: Find maximum in each column
        int[] maxCol = new int[cols];
        for (int j = 0; j < cols; j++) {
            maxCol[j] = Integer.MIN_VALUE;
            for (int i = 0; i < rows; i++) {
                if (mat[i][j] > maxCol[j]) {
                    maxCol[j] = mat[i][j];
                }
            }
        }

        // Step 3: Find saddle point
        boolean saddlePointFound = false;
        for (int i = 0; i < rows; i++) {
            int colIndex = minRowIndex[i]; // Column index of min row value
            if (minRow[i] == maxCol[colIndex]) { // Check if it matches max in that column
                System.out.println("Saddle Point found at: (" + i + ", " + colIndex + ") with value: " + minRow[i]);
                saddlePointFound = true;
            }
        }

        // If no saddle point is found
        if (!saddlePointFound) {
            System.out.println("No Saddle Point Found");
        }

        scanner.close();
    }
}

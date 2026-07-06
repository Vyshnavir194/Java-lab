import java.util.*;

public class MatrixTranspose {
    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        int a[][] = new int[2][2];
        int t[][] = new int[2][2];

        System.out.println("Enter matrix elements:");

        // Input matrix
        for(int i = 0; i < 2; i++) {
            for(int j = 0; j < 2; j++) {
                a[i][j] = sc.nextInt();
            }
        }

        // Find transpose
        for(int i = 0; i < 2; i++) {
            for(int j = 0; j < 2; j++) {
                t[i][j] = a[j][i];
            }
        }

        // Display transpose
        System.out.println("Transpose matrix:");

        for(int i = 0; i < 2; i++) {
            for(int j = 0; j < 2; j++) {
                System.out.print(t[i][j] + " ");
            }
            System.out.println();
        }

        sc.close();
    }
}
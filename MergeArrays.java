import java.util.*;

public class MergeArrays {
    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        int a[] = new int[5];
        int b[] = new int[5];
        int c[] = new int[10];

        System.out.println("Enter 5 elements for first array:");

        for(int i = 0; i < 5; i++) {
            a[i] = sc.nextInt();
        }

        System.out.println("Enter 5 elements for second array:");

        for(int i = 0; i < 5; i++) {
            b[i] = sc.nextInt();
        }

        // Merge arrays
        for(int i = 0; i < 5; i++) {
            c[i] = a[i];
        }

        for(int i = 0; i < 5; i++) {
            c[i + 5] = b[i];
        }

        // Sort in ascending order
        for(int i = 0; i < 10; i++) {
            for(int j = i + 1; j < 10; j++) {

                if(c[i] > c[j]) {
                    int temp = c[i];
                    c[i] = c[j];
                    c[j] = temp;
                }

            }
        }

        // Display
        System.out.println("Merged array in ascending order:");

        for(int i = 0; i < 10; i++) {
            System.out.print(c[i] + " ");
        }

        sc.close();
    }
}
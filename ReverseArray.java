import java.util.*;

public class ReverseArray {
    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        int arr[] = new int[5];

        System.out.println("Enter 5 numbers:");

        // Input array elements
        for(int i = 0; i < 5; i++) {
            arr[i] = sc.nextInt();
        }

        // Reverse using swapping
        int start = 0;
        int end = arr.length - 1;

        while(start < end) {

            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;

            start++;
            end--;
        }

        // Display reversed array
        System.out.println("Reversed array:");

        for(int i = 0; i < 5; i++) {
            System.out.print(arr[i] + " ");
        }

        sc.close();
    }
}
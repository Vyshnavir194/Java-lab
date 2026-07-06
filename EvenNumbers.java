import java.util.*;

public class EvenNumbers {
    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter array size:");
        int size = sc.nextInt();

        int arr[] = new int[size];

        System.out.println("Enter " + size + " elements:");

        // Input elements
        for(int i = 0; i < size; i++) {
            arr[i] = sc.nextInt();
        }

        // Display even numbers
        System.out.println("Even numbers are:");

        for(int i = 0; i < size; i++) {

            if(arr[i] % 2 == 0) {
                System.out.print(arr[i] + " ");
            }

        }

        sc.close();
    }
}
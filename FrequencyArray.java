import java.util.*;

public class FrequencyArray {
    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        int arr[] = new int[5];
        boolean visited[] = new boolean[5];

        System.out.println("Enter 5 elements:");

        // Input elements
        for(int i = 0; i < 5; i++) {
            arr[i] = sc.nextInt();
        }

        // Find frequency
        for(int i = 0; i < 5; i++) {

            if(visited[i] == true) {
                continue;
            }

            int count = 1;

            for(int j = i + 1; j < 5; j++) {

                if(arr[i] == arr[j]) {
                    count++;
                    visited[j] = true;
                }

            }

            System.out.println(arr[i] + " occurs " + count + " times");
        }

        sc.close();
    }
}
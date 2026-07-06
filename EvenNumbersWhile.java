public class EvenNumbersWhile {
    public static void main(String[] args) {
        System.out.println("Even numbers using while loop:");
        int i = 1;                  // Start from 1
        while (i <= 100) {           // Loop until 100
            if (i % 2 == 0) {       // Check if even
                System.out.println(i);
            }
            i++;                     // Increment i
        }
    }
}
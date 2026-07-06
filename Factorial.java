public class Factorial {
    public static void main(String[] args) {

        int num = 5;       // number for factorial
        int fact = 1;      // variable to store result

        for(int i = 1; i <= num; i++) {
            fact = fact * i;
        }

        System.out.println("Factorial of " + num + " is: " + fact);
    }
}
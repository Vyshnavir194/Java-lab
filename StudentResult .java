import java.util.*;

public class StudentResult {
    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        int marks[][] = new int[3][3];
        int total;
        double average;

        System.out.println("Enter marks of 3 students in 3 subjects:");

        // Input marks
        for(int i = 0; i < 3; i++) {
            for(int j = 0; j < 3; j++) {
                marks[i][j] = sc.nextInt();
            }
        }

        // Calculate total and average
        for(int i = 0; i < 3; i++) {

            total = 0;

            for(int j = 0; j < 3; j++) {
                total = total + marks[i][j];
            }

            average = total / 3.0;

            System.out.println("Student " + (i+1));
            System.out.println("Total Marks = " + total);
            System.out.println("Average Marks = " + average);
        }

        sc.close();
    }
}
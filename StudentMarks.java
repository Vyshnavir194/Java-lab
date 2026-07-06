import java.util.*;

public class StudentMarks {
    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        int[] marks = new int[5];
        int sum = 0;
        int highest;
        int aboveAverage = 0;
        double average;

        System.out.println("Enter marks of 5 students:");

        // Input marks
        for(int i = 0; i < 5; i++) {
            marks[i] = sc.nextInt();
            sum += marks[i];
        }

        // Calculate average
        average = (double) sum / 5;

        // Assume first mark is highest
        highest = marks[0];

        // Find highest and count above average
        for(int i = 0; i < 5; i++) {

            if(marks[i] > highest) {
                highest = marks[i];
            }

            if(marks[i] > average) {
                aboveAverage++;
            }
        }

        // Output
        System.out.println("Average Marks = " + average);
        System.out.println("Highest Marks = " + highest);
        System.out.println("Students Scoring Above Average = " + aboveAverage);

        sc.close();
    }
}
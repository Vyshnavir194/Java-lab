import java.util.Scanner;

public class InputTypes {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Integer: ");
        int num = sc.nextInt();

        System.out.print("Enter Float: ");
        float f = sc.nextFloat();

        System.out.print("Enter Double: ");
        double d = sc.nextDouble();

        System.out.print("Enter Character: ");
        char ch = sc.next().charAt(0);

        System.out.print("Enter Boolean: ");
        boolean b = sc.nextBoolean();

        sc.nextLine(); // clear buffer

        System.out.print("Enter String: ");
        String str = sc.nextLine();

        System.out.println("\n--- Output ---");
        System.out.println("Integer: " + num);
        System.out.println("Float: " + f);
        System.out.println("Double: " + d);
        System.out.println("Character: " + ch);
        System.out.println("Boolean: " + b);
        System.out.println("String: " + str);

        sc.close();
    }
}
import java.util.Scanner;

public class Multiplication {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number 1:");
        int n1 = sc.nextInt();

        System.out.println("Enter number 2:");
        int n2 = sc.nextInt();

        int product = n1 * n2;
        System.out.println("Multiplication of these 2 numbers: " + product);

        sc.close();
    }
}

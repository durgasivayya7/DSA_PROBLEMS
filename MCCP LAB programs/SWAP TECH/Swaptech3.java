import java.util.Scanner;

public class Swaptech3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a: ");
        int a = sc.nextInt();
        System.out.print("Enter b: ");
        int b = sc.nextInt();

        if (a != 0 && b != 0) {
            a = a * b;
            b = a / b;
            a = a / b;
            System.out.println("After Swap: a = " + a + ", b = " + b);
        } else {
            System.out.println("Cannot use 0 with multiplication/division method.");
        }

        sc.close();
    }
}

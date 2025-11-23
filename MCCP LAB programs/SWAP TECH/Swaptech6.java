import java.util.Scanner;

public class Swaptech6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = new int[2];
        System.out.print("Enter a: ");
        arr[0] = sc.nextInt();
        System.out.print("Enter b: ");
        arr[1] = sc.nextInt();

        int temp = arr[0];
        arr[0] = arr[1];
        arr[1] = temp;

        System.out.println("After Swap: a = " + arr[0] + ", b = " + arr[1]);
        sc.close();
    }
}

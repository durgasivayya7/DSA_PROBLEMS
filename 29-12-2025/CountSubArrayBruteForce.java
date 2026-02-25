import java.util.Scanner;

public class CountSubArrayBruteForce {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.print("n = ");
        int n = sc.nextInt();
        int arr[] = new int[n];
        System.out.print("arr = ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.print("target = ");
        int target = sc.nextInt();
        int c = 0;
        for (int i = 0; i < n; i++) {
            int s = 0;
            for (int j = i; j < n; j++) {
                s += arr[j];
                if (s == target) {
                    c++;
                }
            }
        }
        System.out.println();
        System.out.println(c);
        sc.close();
    }
}
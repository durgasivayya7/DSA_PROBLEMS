import java.util.Scanner;

public class SumPrimeFactorsN {
    public static int sumOfPowers(int n) {
        int sum = 0;
            int count = 0;
        while (n % 2 == 0) {
            count++;
            n /= 2;
        }
        if (count > 0) {
            sum += count;
        }
        for (int i = 3; i <= Math.sqrt(n); i += 2) {
            count = 0;
            while (n % i == 0) {
                count++;
                n /= i;
            }
            if (count > 0) {
                sum += count;
            }
        }
        if (n > 2) {
            sum += 1;
        }

        return sum;
    }
 public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        int result = sumOfPowers(n);
        System.out.println("Sum of powers of prime factors: " + result);
        sc.close();
    }
}

import java.util.Scanner;
import java.util.Arrays;
public class FibMemo1
{
    public static int fib(int n, int[] memo) 
	{
        if (n == 0) 
			return 0;
        if (n == 1) 
			return 1;
        if (memo[n] != -1) 
			return memo[n];
        return memo[n] = fib(n - 1, memo) + fib(n - 2, memo);
    }

    public static void main(String args[]) 
	{
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n: ");
        int n = sc.nextInt();
        int[] memo = new int[n + 1];
        Arrays.fill(memo, -1);
        System.out.println("Output: " + fib(n, memo));
    }
}
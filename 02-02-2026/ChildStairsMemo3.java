import java.util.Scanner;
import java.util.Arrays;
public class ChildStairsMemo3 
{
    public static int countWays(int n, int[] memo) 
	{
        if (n == 1) 
			return 1;
        if (n == 2) 
			return 2;
        if (n == 3) 
			return 4;
        if (memo[n] != -1) 
			return memo[n];
        return memo[n] = countWays(n-1, memo) + countWays(n-2, memo) + countWays(n-3, memo); //
    }

    public static void main(String args[]) 
	{
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter stairs: ");
        int n = sc.nextInt();
        int[] memo = new int[n + 1];
        Arrays.fill(memo, -1);
        System.out.println("Output: " + countWays(n, memo));
    }
}
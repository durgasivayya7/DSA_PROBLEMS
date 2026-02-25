import java.util.*;
import java.util.Scanner;
import java.util.Arrays;
public class GridPathsMemo4 
{
    public static int paths(int m, int n, int[][] memo) 
	{
        if (m == 1 || n == 1) 
			return 1;
        if (memo[m][n] != -1) 
			return memo[m][n];
        return memo[m][n] = paths(m - 1, n, memo) + paths(m, n - 1, memo);
    }

    public static void main(String args[]) 
	{
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter m and n: ");
        int m = sc.nextInt();
        int n = sc.nextInt();
        int[][] memo = new int[m + 1][n + 1];
        for (int[] row : memo) Arrays.fill(row, -1);
        System.out.println("Output: " + paths(m, n, memo));
    }
}
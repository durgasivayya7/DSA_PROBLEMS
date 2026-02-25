import java.util.*;
import java.util.Scanner;
public class MinSumBruteForce
{
    public static int findMinSumBrute(int a[],int n,int k) 
	{
        int min = Integer.MAX_VALUE;
        for (int i = 0; i <= n - k; i++) 
		{
            int s = 0;
            for (int j = i; j < i + k; j++) 
			s += a[j];
            if (s < min) min = s;
        }
        return min;
    }
    public static void main(String args[]) 
	{
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of elements: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.print("Enter the elements: ");
        for (int i = 0; i < n; i++) 
		arr[i] = sc.nextInt();
        System.out.print("Enter the K value: ");
        int k = sc.nextInt();
        System.out.println("Minimum Sum: " + findMinSumBrute(arr, n, k));
    }
}
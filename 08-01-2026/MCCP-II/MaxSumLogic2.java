import java.util.*;
import java.util.Scanner;
public class MaxSumLogic2 
{
    public static int findMaxSumSW2(int a[],int n,int k) 
	{
        int max = Integer.MIN_VALUE;
        int s = 0;
        for (int i = 0; i < n; i++) 
		{
            s += a[i];
            if (i >= k - 1) 
			{
                if (s > max) max = s;
                s -= a[i - k + 1];
            }
        }
        return max;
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
        System.out.println("Maximum Sum: " + findMaxSumSW2(arr, n, k));
    }
}
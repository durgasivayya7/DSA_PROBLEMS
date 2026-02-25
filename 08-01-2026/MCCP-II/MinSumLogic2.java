import java.util.*;
import java.util.Scanner;
public class MinSumLogic2 
{
    public static int findMinSumSW2(int a[],int n,int k) 
	{
        int min = Integer.MAX_VALUE;
        int s = 0;
        for (int i = 0; i < n; i++) 
		{
            s += a[i];
            if (i >= k - 1) 
			{
                if (s < min) min = s;
                s -= a[i - k + 1];
            }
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
        System.out.println("Minimum Sum: " + findMinSumSW2(arr, n, k));
    }
}
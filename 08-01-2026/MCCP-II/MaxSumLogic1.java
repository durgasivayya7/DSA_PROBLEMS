import java.util.*;
import java.util.Scanner;
public class MaxSumLogic1 
{
    public static int findMaxSumSW1(int a[],int n,int k) 
	{
        int s = 0;
        for (int i = 0; i < k; i++) 
		s += a[i];
        int max = s;
        for (int i = 1; i <= n - k; i++) 
		{
            s = s - a[i - 1] + a[i + k - 1];
            if (s > max) max = s;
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
        System.out.println("Maximum Sum: " + findMaxSumSW1(arr, n, k));
    }
}
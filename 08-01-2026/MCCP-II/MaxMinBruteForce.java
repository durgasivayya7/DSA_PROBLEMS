import java.util.*;
import java.util.Scanner;
public class MaxMinBruteForce 
{
    public static int[] findMaxMinBrute(int a[],int n,int k) 
	{
        int max = Integer.MIN_VALUE, min = Integer.MAX_VALUE;
        for (int i = 0; i <= n - k; i++) 
		{
            int s = 0;
            for (int j = i; j < i + k; j++) 
			s += a[j];
            if (s > max) max = s;
            if (s < min) min = s;
        }
        return new int[]{max, min};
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
        int[] res = findMaxMinBrute(arr, n, k);
        System.out.println("Max Sum: " + res[0] + ", Min Sum: " + res[1]);
    }
}
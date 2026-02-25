import java.util.*;
import java.util.Scanner;
public class MaxElementBruteForce
{
    public static int[] findMaxEleBrute(int a[],int n,int k) 
	{
        int res[] = new int[n - k + 1];
        for (int i = 0; i <= n - k; i++) 
		{
            int max = a[i];
            for (int j = 1; j < k; j++) 
			{
                if (a[i + j] > max) 
				max = a[i + j];
            }
            res[i] = max;
        }
        return res;
    }
    public static void main(String args[]) 
	{
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of elements: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.print("Enter the elements: ");
        for (int i = 0; i < n; i++) arr[i] = sc.nextInt();
        System.out.print("Enter the K value: ");
        int k = sc.nextInt();
        int[] res = findMaxEleBrute(arr, n, k);
        for (int x : res) System.out.print(x + " ");
    }
}
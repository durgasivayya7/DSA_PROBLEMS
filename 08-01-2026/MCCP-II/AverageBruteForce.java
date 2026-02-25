import java.util.*;
import java.util.Scanner;
public class AverageBruteForce
{
    public static double[] findAvgBrute(int a[],int n,int k) 
	{
        double res[] = new double[n - k + 1];
        for (int i = 0; i <= n - k; i++) 
		{
            double s = 0;
            for (int j = i; j < i + k; j++) 
			s = s + a[j];
            res[i] = s / k;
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
        for (int i = 0; i < n; i++) 
		arr[i] = sc.nextInt();
        System.out.print("Enter the K value: ");
        int k = sc.nextInt();
        double[] res = findAvgBrute(arr, n, k);
        for (double x : res) System.out.print(x + " ");
    }
}
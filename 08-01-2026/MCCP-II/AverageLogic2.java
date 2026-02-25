import java.util.*;
import java.util.Scanner;
public class AverageLogic2 
{
    public static double[] findAvgSW2(int a[],int n,int k) 
	{
        double res[] = new double[n - k + 1];
        double s = 0;
        for (int i = 0; i < n; i++) 
		{
            s += a[i];
            if (i >= k - 1) 
			{
                res[i - k + 1] = s / k;
                s -= a[i - k + 1];
            }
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
        double[] res = findAvgSW2(arr, n, k);
        for (double x : res) 
		System.out.print(x + " ");
    }
}
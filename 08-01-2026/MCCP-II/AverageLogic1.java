import java.util.*;
import java.util.Scanner;
public class AverageLogic1
{
    public static double[] findAvgSW1(int a[], int n, int k) 
	{
        double res[] = new double[n - k + 1];
        double s = 0;
        for (int i = 0; i < k; i++) s += a[i];
        res[0] = s / k;
        for (int i = 1; i <= n - k; i++) 
		{
            s = s - a[i - 1] + a[i + k - 1];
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
        double[] res = findAvgSW1(arr, n, k);
        for (double x : res) 
		System.out.print(x + " ");
    }
}
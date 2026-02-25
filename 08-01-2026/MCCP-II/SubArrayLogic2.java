import java.util.*;
import java.util.Scanner;
public class SubArrayLogic2
{
    public static int[] findSumSW2(int a[], int n, int k) 
	{
        int res[] = new int[n - k + 1];
        int s = 0;
        for(int i = 0; i < n; i++) 
		{
            s = s + a[i];
            if(i >= k - 1) 
			{
                res[i - k + 1] = s;
                s = s - a[i - k + 1];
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
        for(int i = 0; i < n; i++) 
		arr[i] = sc.nextInt();
        System.out.print("Enter the K value: ");
        int k = sc.nextInt();
        int[] res = findSumSW2(arr, n, k);
        for (int x : res) 
		System.out.print(x + " ");
    }
}
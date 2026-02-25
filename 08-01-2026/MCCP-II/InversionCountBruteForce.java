import java.util.*;
import java.util.Scanner;
class InversionCountBruteForce 
{
    public static int getInvCount(int arr[], int n) 
	{
        int inv_count = 0;
        for (int i = 0; i < n - 1; i++) 
		{
            for (int j = i + 1; j < n; j++) 
			{
                if (arr[i] > arr[j]) 
				{
                    inv_count++;
                }
            }
        }
        return inv_count;
    }
    public static void main(String[] args) 
	{
        Scanner sc = new Scanner(System.in);
        System.out.println("--- Inversion Count (Brute Force) ---");
        System.out.print("Enter n: ");
        int n = sc.nextInt();
        int arr[] = new int[n];
        System.out.println("Enter elements:");
        for (int i = 0; i < n; i++) 
		{
            arr[i] = sc.nextInt();
        }
        System.out.println("Number of inversions are: " + getInvCount(arr, n));
    }
}
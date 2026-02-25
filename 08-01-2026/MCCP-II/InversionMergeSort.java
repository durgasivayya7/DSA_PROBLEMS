import java.util.*;
import java.util.Scanner;
public class InversionMergeSort 
{
    public static int mergeAndCount(int arr[], int l, int m, int r) 
	{
        int n1 = m - l + 1;
        int n2 = r - m;

        int left[] = new int[n1];
        int right[] = new int[n2];

        for (int i = 0; i < n1; i++)
            left[i] = arr[l + i];
        for (int j = 0; j < n2; j++)
            right[j] = arr[m + 1 + j];
			
        int i = 0, j = 0, k = l, swaps = 0;
        while (i < n1 && j < n2) 
		{
            if (left[i] <= right[j]) 
			{
                arr[k++] = left[i++];
            } 
			else 
			{
                arr[k++] = right[j++];
                swaps += (n1 - i);
            }
        }
        while (i < n1)
            arr[k++] = left[i++];
        while (j < n2)
            arr[k++] = right[j++];

        return swaps;
    }
    public static int mergeSortAndCount(int arr[], int l, int r) 
	{
        int count = 0;
        if (l < r) 
		{
            int m = (l + r) / 2;
            count += mergeSortAndCount(arr, l, m);
            count += mergeSortAndCount(arr, m + 1, r);
            count += mergeAndCount(arr, l, m, r);
        }
        return count;
    }
    public static void main(String[] args) 
	{
        Scanner sc = new Scanner(System.in);
        System.out.println("--- Inversion Count (Using Merge Sort) ---");
        System.out.print("Enter n: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter elements:");
        for (int i = 0; i < n; i++) 
		{
            arr[i] = sc.nextInt();
        }
        System.out.println("Number of inversions are: " + mergeSortAndCount(arr, 0, arr.length - 1));
    }
}
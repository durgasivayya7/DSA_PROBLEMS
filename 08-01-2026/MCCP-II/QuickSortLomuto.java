import java.util.*;
import java.util.Scanner;
public class QuickSortLomuto 
{
    public static void swap(int[] a, int i, int j) 
	{
        int temp = a[i];
        a[i] = a[j];
        a[j] = temp;
    }
    public static void qSort(int[] a, int l, int h) 
	{
        if (l < h) 
		{
            int p = partitioning(a, l, h);
            qSort(a, l, p - 1);
            qSort(a, p + 1, h);
        }
    }
    public static int partitioning(int[] a, int l, int h) 
	{
        int pivot = a[h];
        int i = l - 1;
        for(int j = l; j < h; j++) 
		{
            if (a[j] < pivot) 
			{
                i++;
                swap(a, i, j);
            }
        }
        swap(a, i + 1, h);
        return i + 1;
    }
    public static void main(String[] args) 
	{
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of elements: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter " + n + " elements:");
        for (int i = 0; i < n; i++) 
		{
            arr[i] = sc.nextInt();
        }
        System.out.println("Original Array: " + java.util.Arrays.toString(arr));
        qSort(arr, 0, n - 1);
        System.out.println("Sorted Array (Lomuto): " + java.util.Arrays.toString(arr));
        sc.close();
    }
}
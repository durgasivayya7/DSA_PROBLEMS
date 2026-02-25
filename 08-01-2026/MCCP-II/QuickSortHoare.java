import java.util.*;
import java.util.Scanner;
public class QuickSortHoare 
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
            int p = partition(a, l, h);
            qSort(a, l, p);
            qSort(a, p + 1, h);
        }
    }
    public static int partition(int[] a, int l, int h) 
	{
        int p = a[l];
        int i = l - 1;
        int j = h + 1;
        while(true) 
		{
            do 
			{
                i++;
            } 
			while (a[i] < p);
            do 
			{
                j--;
            } 
			while(a[j] > p);
            if(i < j) 
			{
                swap(a, i, j);
            } 
			else 
			{
                return j;
            }
        }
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
        System.out.println("Sorted Array (Hoare): " + java.util.Arrays.toString(arr));
        sc.close();
    }
}
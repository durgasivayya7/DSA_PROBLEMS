import java.util.*;
import java.util.Scanner;
public class ArrayListBruteForce
{
	public static ArrayList<Integer> findSumBruteList(int a[],int n,int k) 
	{
        ArrayList<Integer> res = new ArrayList<>();
        for (int i = 0; i <= n - k; i++) 
		{
            int s = 0;
            for (int j = i; j < i + k; j++) 
				s = s + a[j];
            res.add(s);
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
        ArrayList<Integer> res = findSumBruteList(arr, n, k);
        System.out.println(res);
    }
}
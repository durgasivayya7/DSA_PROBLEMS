import java.util.*;
import java.util.Scanner;
public class ArrayListLogic1
{
    public static ArrayList<Integer> findSumSW1List(int a[],int n,int k) 
	{
        ArrayList<Integer> res = new ArrayList<>();
        int s = 0;
        for (int i = 0; i < k; i++) s += a[i];
        res.add(s);
        for (int i = 1; i <= n - k; i++) 
		{
            s = s - a[i - 1] + a[i + k - 1];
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
        System.out.println(findSumSW1List(arr, n, k));
    }
}
import java.util.*;
import java.util.Scanner;
public class MaxElementPriorityQueue 
{
    public static int[] findMaxElePQ(int a[],int n,int k) 
	{
        int res[] = new int[n - k + 1];
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
        for(int i = 0; i < k; i++) 
		pq.add(a[i]);
        res[0] = pq.peek();
        for (int i = 1; i <= n - k; i++) 
		{
            pq.remove(a[i - 1]);
            pq.add(a[i + k - 1]);
            res[i] = pq.peek();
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
        int[] res = findMaxElePQ(arr, n, k);
        for (int x : res) 
		System.out.print(x + " ");
    }
}
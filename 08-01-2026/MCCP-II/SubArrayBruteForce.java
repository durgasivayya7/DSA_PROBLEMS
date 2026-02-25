import java.util.*;
import java.util.Scanner;
public class SubArrayBruteForce
{
	public static int[] findMaxSum(int a[],int n,int k)
	{
		int res[]=new int[n-k+1];
		for(int i=0;i<=n-k;i++)
		{
			int s=0;
			for(int j=i;j<i+k;j++)
			{
				s=s+a[j];
			}
			res[i]=s;
		}
		return res;
	}
	
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number of elements: ");
		int n=sc.nextInt();
		int[] arr=new int[n];
		System.out.println("Enter the elements: ");
		for(int i=0;i<n;i++)
			arr[i]=sc.nextInt();
		System.out.println("Enter the K value: ");
		int k=sc.nextInt();
		int[] res=findMaxSum(arr,n,k);
		for(int x:res)
			System.out.print(x+" ");
	}
}
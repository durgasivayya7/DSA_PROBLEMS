import java.util.*;
public class IncreasingSubarraysSlidingWindow 
{
    public static void main(String args[])
	{
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr[] = new int[n];
        for(int i=0;i<n;i++) arr[i]=sc.nextInt();

        long count = 0;
        int len = 1;

        for(int i = 1; i < n; i++)
		{
            if(arr[i] > arr[i-1])
			{
                len++;
            } 
			else 
			{
                count += (long)(len-1)*len/2;
                len = 1;
            }
        }

        count += (long)(len-1)*len/2;
        System.out.println(count);
    }
}
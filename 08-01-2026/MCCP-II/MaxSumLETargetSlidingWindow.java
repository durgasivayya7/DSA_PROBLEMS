import java.util.*;
public class MaxSumLETargetSlidingWindow
{
    public static void main(String args[])
	{
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr[] = new int[n];
        for(int i=0;i<n;i++) 
		arr[i]=sc.nextInt();
        int target = sc.nextInt();

        int left = 0;
        int sum = 0;
        int maxSum = 0;

        for(int right = 0; right < n; right++)
		{
            sum += arr[right];

            while(sum > target)
			{
                sum -= arr[left];
                left++;
            }

            maxSum = Math.max(maxSum, sum);
        }
        System.out.println(maxSum);
    }
}
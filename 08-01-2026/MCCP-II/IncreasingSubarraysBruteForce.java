import java.util.*;
public class IncreasingSubarraysBruteForce
{
    public static void main(String args[])
	{
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr[] = new int[n];
        for(int i=0;i<n;i++) arr[i]=sc.nextInt();

        int count=0;

        for(int i=0;i<n;i++)
		{
            for(int j=i+1;j<n;j++)
			{
                if(isIncreasing(arr, i, j))
                    count++;
            }
        }
        System.out.println(count);
    }
    static boolean isIncreasing(int[] arr, int l, int r)
	{
        for(int i=l;i<r;i++)
		{
            if(arr[i] >= arr[i+1]) return false;
        }
        return true;
    }
}
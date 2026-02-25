import java.util.*;
public class LongestSubArrayLenBF 
{
    public static void main(String args[]) 
	{
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of elements: ");
        int n = sc.nextInt();
        int arr[] = new int[n];
        System.out.println("Enter elements: ");
        
		for (int i = 0; i < n; i++) 
		{
            arr[i] = sc.nextInt();
        }
        System.out.println("Enter target sum: ");
        int target = sc.nextInt();
        int maxLen = 0;
        for (int i = 0; i < n; i++) 
		{
            int s = 0;
            for (int j = i; j < n; j++) 
			{
                s += arr[j];
                if (s == target) 
				{
                    maxLen = Math.max(maxLen, j - i + 1);
                }
            }
        }
        System.out.println(maxLen);
        
		sc.close();
    }
}
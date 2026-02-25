import java.util.*;
public class MinOpsArrayEqual 
{
    static int minOperations2(int[] a, int n) 
	{
        Arrays.sort(a);
        int sub = a[n / 2];
        int res = 0;
        for (int i = 0; i < n; i++) 
		{
            res = res + Math.abs(a[i] - sub);
        }
        return res;
    }

    public static void main(String args[]) 
	{
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter size of array:");
        int n = sc.nextInt();
        int[] a = new int[n];

        System.out.println("Enter elements:");
        for (int i = 0; i < n; i++) a[i] = sc.nextInt();

        System.out.println("Minimum operations: " + minOperations2(a, n));
    }
}
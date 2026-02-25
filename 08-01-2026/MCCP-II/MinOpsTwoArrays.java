import java.util.*;
public class MinOpsTwoArrays 
{
    static int minOperations(int[] a, int[] b, int n) 
	{
        Arrays.sort(a);
        Arrays.sort(b);
        int res = 0;
        for (int i = 0; i < n; i++) 
		{
            res = res + Math.abs(a[i] - b[i]);
        }
        return res;
    }

    public static void main(String args[]) 
	{
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter size of arrays:");
        int n = sc.nextInt();
        int[] a = new int[n];
        int[] b = new int[n];

        System.out.println("Enter elements for first array:");
        for (int i = 0; i < n; i++) a[i] = sc.nextInt();
        System.out.println("Enter elements for second array:");
        for (int i = 0; i < n; i++) b[i] = sc.nextInt();
        System.out.println("Minimum operations: " + minOperations(a, b, n));
    }
}
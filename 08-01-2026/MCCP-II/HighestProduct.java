import java.util.*;
public class HighestProduct 
{
 
    static int highestProduct(int[] a, int n)
	{
        Arrays.sort(a);
        
        int res1 = a[n-1] * a[n-2] * a[n-3];
        
        int res2 = a[0] * a[1] * a[n-1];
        
        if (res1 > res2) 
		{
            return res1;
        } 
		else 
		{
            return res2;
        }
    }

    public static void main(String args[]) 
	{
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter size of array:");
        int n = sc.nextInt();
        int[] a = new int[n];

        System.out.println("Enter elements:");
        for (int i = 0; i < n; i++) a[i] = sc.nextInt();

        System.out.println("Highest product: " + highestProduct(a, n));
    }
}
import java.util.*;
public class CoinChange 
{

    static int coinChange(int V) 
	{
        int[] a = {1, 2, 5, 10, 20, 50, 100, 200, 500, 2000};
        int res = 0;
        
        for (int i = a.length - 1; i >= 0; i--) 
		{
            if (V >= a[i]) 
			{
                res = res + (V / a[i]);
                V = V % a[i];
            }
        }
        
		return res;
    }

    public static void main(String args[]) 
	{
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter amount V:");
        int V = sc.nextInt();

        System.out.println("Minimum coins/notes required: " + coinChange(V));
    }
}
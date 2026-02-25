import java.util.*;
public class MaxTasks
{
    
	static int maxTasks(int[] a, int n, int T) 
	{
        Arrays.sort(a);
        int c = 0;
        int res = 0;
        
        for (int i = 0; i < n; i++) 
		{
            if (res + a[i] <= T) 
			{
                res = res + a[i];
                c++;
            } 
			else 
			{
                break;
            }
        }
        return c;
    }

    public static void main(String args[]) 
	{
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of tasks:");
        int n = sc.nextInt();
        System.out.println("Enter total time T:");
        int T = sc.nextInt();
        
        int[] a = new int[n];
        System.out.println("Enter task durations:");
        for (int i = 0; i < n; i++) a[i] = sc.nextInt();

        System.out.println("Max tasks completed: " + maxTasks(a, n, T));
    }
}
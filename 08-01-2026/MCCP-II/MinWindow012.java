import java.util.*;
public class MinWindow012 
{
    static int minWindow(String s) 
	{
        int[] count = new int[3];
        int i = 0;
        int ans = Integer.MAX_VALUE;
        int found = 0;

        for (int j = 0; j < s.length(); j++) 
		{ 
            int val = s.charAt(j) - '0';
            
            if (count[val] == 0) found++;
            count[val]++;

            while (found == 3) 
			{
                ans = Math.min(ans, j - i + 1);
                
                int leftVal = s.charAt(i) - '0';
                count[leftVal]--;
                
                if (count[leftVal] == 0) found--;
                i++;
            }
        }
        if (ans == Integer.MAX_VALUE) return -1;
        return ans;
    }

    public static void main(String args[]) 
	{
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter string (containing only 0,1,2):");
        String s = sc.next();
        System.out.println("Minimum length substring: " + minWindow(s));
    }
}
import java.util.*;
public class MinWindowSlidingWindow
{
    public static void main(String args[])
	{
        Scanner sc = new Scanner(System.in);
        String s = sc.next();

        int n = s.length();
        int[] freq = new int[3];
        int count = 0;
        int left = 0, ans = Integer.MAX_VALUE;

        for(int right = 0; right < n; right++)
		{
            freq[s.charAt(right)-'0']++;

            if(freq[0]>0 && freq[1]>0 && freq[2]>0)
			{
                while(freq[s.charAt(left)-'0'] > 1)
				{
                    freq[s.charAt(left)-'0']--;
                    left++;
                }
                ans = Math.min(ans, right-left+1);
            }
        }
        System.out.println(ans == Integer.MAX_VALUE ? -1 : ans);
    }
}
import java.util.*;
public class LongestSubstringBrute1 
{
    public static void main(String[] args) 
	{
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter String (only lowercase letters): ");
        String s = sc.next();

        int n = s.length();
        int maxLen = 0;

        for (int i = 0; i < n; i++) 
		{
            for (int j = i; j < n; j++) 
			{

                if (isUnique(s, i, j)) 
				{
                    maxLen = Math.max(maxLen, j - i + 1);
                }
            }
        }

        System.out.println("Length of Longest Unique Substring = " + maxLen);
    }

    static boolean isUnique(String s, int start, int end) 
	{
        boolean[] freq = new boolean[26];

        for (int i = start; i <= end; i++) 
		{
            int index = s.charAt(i) - 'a';
            if (freq[index]) 
			{
                return false;
            }
            freq[index] = true;
        }
        return true;
    }
}
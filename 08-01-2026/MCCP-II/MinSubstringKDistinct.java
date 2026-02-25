import java.util.*;
public class MinSubstringKDistinct 
{
    static int minSubstringK(String s, int k) 
	{
        Map<Character, Integer> map = new HashMap<>();
        int i = 0;
        int minLen = Integer.MAX_VALUE;
        for (int j = 0; j < s.length(); j++) 
		{
            char right = s.charAt(j);
            map.put(right, map.getOrDefault(right, 0) + 1);

            while (map.size() >= k) 
			{
                minLen = Math.min(minLen, j - i + 1);
                
                char left = s.charAt(i);
                map.put(left, map.get(left) - 1);
                if (map.get(left) == 0) 
				{
                    map.remove(left);
                }
                i++;
            }
        }
        if (minLen == Integer.MAX_VALUE) return -1;
        return minLen;
    }

    public static void main(String args[]) 
	{
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter string:");
        String s = sc.next();
        System.out.println("Enter k:");
        int k = sc.nextInt();
        System.out.println("Minimum length: " + minSubstringK(s, k));
    }
}
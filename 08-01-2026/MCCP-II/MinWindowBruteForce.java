import java.util.*;
public class MinWindowBruteForce
{
    public static void main(String args[])
	{
        Scanner sc = new Scanner(System.in);
        String s = sc.next();

        int n = s.length();
        int min = Integer.MAX_VALUE;

        for(int i = 0; i < n; i++)
		{
            for(int j = i; j < n; j++)
			{
                if(contains012(s.substring(i, j+1)))
				{
                    min = Math.min(min, j-i+1);
                }
            }
        }

        if(min == Integer.MAX_VALUE)
            System.out.println(-1);
        else
            System.out.println(min);
    }

    static boolean contains012(String str)
	{
        boolean zero=false, one=false, two=false;
        for(char c: str.toCharArray())
		{
            if(c=='0') zero=true;
            if(c=='1') one=true;
            if(c=='2') two=true;
        }
        return zero && one && two;
    }
}
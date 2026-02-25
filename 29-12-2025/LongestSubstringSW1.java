import java.util.*;
public class LongestSubstringSW1 
{
    public static void main(String args[]) 
	{
        Scanner sc=new Scanner(System.in);

        System.out.print("s = ");
        String str=sc.nextLine();

        int n=str.length();
        boolean f[]=new boolean[256];
        int i=0,j=0,res=0;

        while(j<n)
		{
            if(!f[str.charAt(j)])
			{
                f[str.charAt(j)]=true;
                res=Math.max(res,j-i+1);
                j++;
            }
			else
			{
                f[str.charAt(i)]=false;
                i++;
            }
        }

        System.out.println();
        System.out.println(res);
        sc.close();
    }
}
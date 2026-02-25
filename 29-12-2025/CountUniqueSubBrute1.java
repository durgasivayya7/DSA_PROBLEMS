import java.util.*;

public class CountUniqueSubBrute1 
{
    public static void main(String args[]) 
	{
        Scanner sc=new Scanner(System.in);

        System.out.print("s = ");
        String str=sc.nextLine();

        int n=str.length();
        int c=0;

        for(int i=0;i<n;i++)
		{
            boolean f[]=new boolean[256];
            for(int j=i;j<n;j++)
			{
                if(f[str.charAt(j)]) break;
                f[str.charAt(j)]=true;
                c++;
            }
        }

        System.out.println();
        System.out.println(c);
        sc.close();
    }
}
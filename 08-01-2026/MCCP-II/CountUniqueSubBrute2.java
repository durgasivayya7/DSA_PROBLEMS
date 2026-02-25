import java.util.*;
public class CountUniqueSubBrute2 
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
            for(int j=i;j<n;j++)
			{
                boolean f[]=new boolean[256];
                boolean ok=true;

                for(int k=i;k<=j;k++)
				{
                    char ch=str.charAt(k);
                    if(f[ch])
					{
                        ok=false;
                        break;
                    }
                    f[ch]=true;
                }
                if(ok) c++;
            }
        }

        System.out.println();
        System.out.println(c);
        sc.close();
    }
}
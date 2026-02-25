import java.util.*;
public class CountUniqueSubSW1 
{
    public static void main(String args[]) 
	{
        Scanner sc=new Scanner(System.in);

        System.out.print("s = ");
        String str=sc.nextLine();

        boolean f[]=new boolean[256];
        int i=0,c=0;

        for(int j=0;j<str.length();j++)
		{
            while(f[str.charAt(j)])
			{
                f[str.charAt(i)]=false;
                i++;
            }
            f[str.charAt(j)]=true;
            c+=j-i+1;
        }

        System.out.println();
        System.out.println(c);
        sc.close();
    }
}
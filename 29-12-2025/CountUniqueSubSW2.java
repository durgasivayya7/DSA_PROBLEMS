import java.util.*;
public class CountUniqueSubSW2 
{
    public static void main(String[] args) 
	{
        Scanner sc=new Scanner(System.in);

        System.out.print("s = ");
        String str=sc.nextLine();

        int last[]=new int[256];
        Arrays.fill(last,-1);

        int i=0,c=0;

        for(int j=0;j<str.length();j++)
		{
		
            i=Math.max(i,last[str.charAt(j)]+1);
            last[str.charAt(j)]=j;
            c+=j-i+1;
        }

        System.out.println();
        System.out.println(c);
        sc.close();
    }
}
import java.util.*;
public class LongestLengthHashMapL1
{
    public static void main(String args[]) 
	{
        Scanner sc=new Scanner(System.in);

        System.out.print("n = ");
        int n=sc.nextInt();

        int arr[]=new int[n];
        System.out.print("arr = ");
        for(int i=0;i<n;i++) arr[i]=sc.nextInt();

        System.out.print("target = ");
        int target=sc.nextInt();

        HashMap<Integer,Integer> hm=new HashMap<>();
        int psum=0,res=0;

        for(int i=0;i<n;i++)
		{
            psum+=arr[i];

            if(psum==target) res=Math.max(res,i+1);
            else if(hm.containsKey(psum-target))
			{
                res=Math.max(res,i-hm.get(psum-target));
            }

            if(!hm.containsKey(psum)) hm.put(psum,i);
        }

        System.out.println();
        System.out.println(res);
        sc.close();
    }
}
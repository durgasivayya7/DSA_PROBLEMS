import java.util.HashMap;
import java.util.Scanner;
public class VariableHashMapL1 
{
    public static void main(String args[]) 
	{
        Scanner sc=new Scanner(System.in);
        System.out.print("n = ");
        int n=sc.nextInt();
        int arr[]=new int[n];
        System.out.print("arr = ");
        for(int i=0;i<n;i++)
		{
            arr[i]=sc.nextInt();
        }
        System.out.print("target = ");
        int target=sc.nextInt();
        HashMap<Integer,Integer> hm=new HashMap<>();
        int psum=0,sidx=0,eidx=-1,res=0;
        for(int i=0;i<n;i++)
		{
            psum+=arr[i];
            if(psum==target)
			{
                int len=i+1;
                if(len>res)
				{
                    res=len;
                    sidx=0;
                    eidx=i;
                }
            }
			else if(hm.containsKey(psum-target))
			{
                int len=i-hm.get(psum-target);
                if(len>res)
				{
                    res=len;
                    sidx=hm.get(psum-target)+1;
                    eidx=i;
                }
            }
            if(!hm.containsKey(psum))
			{
                hm.put(psum,i);
            }
        }
        System.out.println();
        if(eidx==-1)
		{
            System.out.println("No subarray found with given sum");
        }
		else
		{
            for(int i=sidx;i<=eidx;i++)
			{
                System.out.print(arr[i]+" ");
            }
        }
        sc.close();
    }
}
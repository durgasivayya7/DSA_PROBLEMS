import java.util.Scanner;
public class VariableBruteForce 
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
        int sidx=0,eidx=-1,res=0;
        for(int i=0;i<n;i++)
		{
            int s=0;
            for(int j=i;j<n;j++)
			{
                s+=arr[j];
                if(s==target)
				{
                    int len=j-i+1;
                    if(len>res)
					{
                        res=len;
                        sidx=i;
                        eidx=j;
                    }
                }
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
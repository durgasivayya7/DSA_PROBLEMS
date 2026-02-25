import java.util.*;

public class FirstNegativeBrute {
    static int[] firstNeg(int[] a,int k){
        int n=a.length,idx=0;
        int[] res=new int[n-k+1];
        for(int i=0;i<=n-k;i++){
            int val=0;
            for(int j=i;j<i+k;j++){
                if(a[j]<0){ val=a[j]; break; }
            }
            res[idx++]=val;
        }
        return res;
    }

    public static void main(String[] args){
        int[] arr={-8,2,3,-6,10};
        int k=2;
        System.out.println(Arrays.toString(firstNeg(arr,k)));
    }
}

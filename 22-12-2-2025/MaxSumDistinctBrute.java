import java.util.*;

public class MaxSumDistinctBrute {
    static int maxSum(int[] a,int k){
        int n=a.length,ans=0;
        for(int i=0;i<=n-k;i++){
            HashSet<Integer> set=new HashSet<>();
            int sum=0;
            for(int j=i;j<i+k;j++){
                if(set.contains(a[j])){ sum=0; break; }
                set.add(a[j]);
                sum+=a[j];
            }
            ans=Math.max(ans,sum);
        }
        return ans;
    }

    public static void main(String[] args){
        int[] arr={1,5,4,2,9,9,9};
        int k=3;
        System.out.println(maxSum(arr,k));
    }
}

import java.util.*;

public class DistinctBrute {
    static int[] countDistinct(int[] a,int k){
        int n=a.length,idx=0;
        int[] res=new int[n-k+1];
        for(int i=0;i<=n-k;i++){
            HashSet<Integer> set=new HashSet<>();
            for(int j=i;j<i+k;j++) set.add(a[j]);
            res[idx++]=set.size();
        }
        return res;
    }

    public static void main(String[] args){
        int[] arr={1,2,1,3,4,2,3};
        int k=4;
        System.out.println(Arrays.toString(countDistinct(arr,k)));
    }
}

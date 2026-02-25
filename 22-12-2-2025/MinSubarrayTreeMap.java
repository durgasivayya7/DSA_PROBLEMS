import java.util.*;

public class MinSubarrayTreeMap {
    static int[] minSub(int[] a,int k){
        int n=a.length,idx=0;
        int[] res=new int[n-k+1];
        TreeMap<Integer,Integer> map=new TreeMap<>();
        for(int i=0;i<n;i++){
            map.put(a[i],map.getOrDefault(a[i],0)+1);
            if(i>=k){
                map.put(a[i-k],map.get(a[i-k])-1);
                if(map.get(a[i-k])==0) map.remove(a[i-k]);
            }
            if(i>=k-1) res[idx++]=map.firstKey();
        }
        return res;
    }

    public static void main(String[] args){
        int[] arr={4,2,1,3,5};
        int k=2;
        System.out.println(Arrays.toString(minSub(arr,k)));
    }
}

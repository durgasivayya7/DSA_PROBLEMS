import java.util.HashSet;

public class MaxSumDistinctSliding {
    static int maxSum(int[] a,int k){
        int l=0,sum=0,ans=0;
        HashSet<Integer> set=new HashSet<>();
        for(int r=0;r<a.length;r++){
            while(set.contains(a[r])){
                set.remove(a[l]);
                sum-=a[l++];
            }
            set.add(a[r]);
            sum+=a[r];
            if(r-l+1==k){
                ans=Math.max(ans,sum);
                set.remove(a[l]);
                sum-=a[l++];
            }
        }
        return ans;
    }

    public static void main(String[] args){
        int[] arr={1,5,4,2,9,9,9};
        int k=3;
        System.out.println(maxSum(arr,k));
    }
}

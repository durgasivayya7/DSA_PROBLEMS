import java.util.*;

public class FirstNegativeDeque {
    static int[] firstNeg(int[] a,int k){
        int n=a.length,idx=0;
        int[] res=new int[n-k+1];
        Deque<Integer> dq=new ArrayDeque<>();
        for(int i=0;i<n;i++){
            if(a[i]<0) dq.offer(i);
            if(!dq.isEmpty() && dq.peek()<=i-k) dq.poll();
            if(i>=k-1) res[idx++]=dq.isEmpty()?0:a[dq.peek()];
        }
        return res;
    }

    public static void main(String[] args){
        int[] arr={-8,2,3,-6,10};
        int k=2;
        System.out.println(Arrays.toString(firstNeg(arr,k)));
    }
}

import java.util.*;

public class MinSubarrayDeque {
    static int[] minSub(int[] a,int k){
        int n=a.length,idx=0;
        int[] res=new int[n-k+1];
        Deque<Integer> dq=new ArrayDeque<>();
        for(int i=0;i<n;i++){
            if(!dq.isEmpty() && dq.peek()<=i-k) dq.poll();
            while(!dq.isEmpty() && a[dq.peekLast()]>=a[i]) dq.pollLast();
            dq.offer(i);
            if(i>=k-1) res[idx++]=a[dq.peek()];
        }
        return res;
    }

    public static void main(String[] args){
        int[] arr={4,2,1,3,5};
        int k=2;
        System.out.println(Arrays.toString(minSub(arr,k)));
    }
}

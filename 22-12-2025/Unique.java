
import java.util.HashMap;

class Unique{
    public static int[] Uniquewindow(int a[],int n,int k){
        if (k > n || k <= 0) return new int[0];
        int resLen = n - k + 1;
        int res[] = new int[resLen];
        HashMap<Integer,Integer> hm = new HashMap<>();

        for (int i = 0; i < k; i++) {
            hm.put(a[i], hm.getOrDefault(a[i], 0) + 1);
        }
        res[0] = hm.size();

        for (int i = k; i < n; i++) {
            int add = a[i];
            hm.put(add, hm.getOrDefault(add, 0) + 1);

            int remove = a[i - k];
            int cnt = hm.get(remove);
            if (cnt == 1) hm.remove(remove);
            else hm.put(remove, cnt - 1);

            res[i - k + 1] = hm.size();
        }
        return res;
    }
    public static void main(String[] args) {
        int a[]={-3,-2,-5,-8,-6,6,4,9,-3};
        int k=3;
        int n=a.length;
        int res[]=Uniquewindow(a,n,k);
        for(int i=0;i<res.length;i++){
            System.out.print(res[i]+" ");
        }
    }
}


    

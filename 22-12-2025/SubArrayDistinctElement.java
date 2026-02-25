import java.util.HashMap;

class SubArrayDistinctElement {
    public static int maxSumDistinctK(int[] a, int n, int k) {
    if (k > n || k <= 0) return 0;
    HashMap<Integer,Integer> hm = new HashMap<>();
    int sum = 0, max = 0;
    for (int i = 0; i < n; i++) {
        sum += a[i];
        hm.put(a[i], hm.getOrDefault(a[i], 0) + 1);
        if (i >= k) {
            int rem = a[i - k];
            sum -= rem;
            int c = hm.get(rem);
            if (c == 1) hm.remove(rem);
            else hm.put(rem, c - 1);
        }
        if (i >= k - 1 && hm.size() == k) max = Math.max(max, sum);
    }

    return max;
}
    public static void main(String[] args) {
        int[] a = {1,5,4,2,9,9,9};
        int k = 3;
        int n = a.length;
        int ans = maxSumDistinctK(a, n, k);
        System.out.println(ans);
    }
}
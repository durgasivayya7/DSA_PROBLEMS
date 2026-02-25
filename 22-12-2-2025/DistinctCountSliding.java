import java.util.Arrays;
import java.util.HashMap;

class DistinctCountSliding {
    static int[] countDistinct(int[] a, int k) {
        int n = a.length, idx = 0;
        int[] res = new int[n - k + 1];
        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < n; i++) {
            map.put(a[i], map.getOrDefault(a[i], 0) + 1);

            if (i >= k) {
                map.put(a[i - k], map.get(a[i - k]) - 1);
                if (map.get(a[i - k]) == 0)
                    map.remove(a[i - k]);
            }

            if (i >= k - 1)
                res[idx++] = map.size();
        }
        return res;
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 1, 3, 4, 2, 3};
        int k = 4;

        System.out.println(Arrays.toString(countDistinct(arr, k)));
    }
}

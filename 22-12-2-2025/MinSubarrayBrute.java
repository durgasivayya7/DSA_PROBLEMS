import java.util.Arrays;
class MinSubarrayBrute {
    static int[] minSub(int[] a, int k) {
        int n = a.length, idx = 0;
        int[] res = new int[n - k + 1];

        for (int i = 0; i <= n - k; i++) {
            int min = a[i];
            for (int j = i; j < i + k; j++)
                min = Math.min(min, a[j]);
            res[idx++] = min;
        }
        return res;
    }

    public static void main(String[] args) {
        int[] arr = {4, 2, 1, 3, 5};
        int k = 2;

        System.out.println(Arrays.toString(minSub(arr, k)));
    }
}

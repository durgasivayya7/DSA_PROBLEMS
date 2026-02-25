import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

class MaxSubarrayDeque {
    static int[] maxSub(int[] a, int k) {
        int n = a.length, idx = 0;
        int[] res = new int[n - k + 1];
        Deque<Integer> dq = new ArrayDeque<>();

        for (int i = 0; i < n; i++) {
            if (!dq.isEmpty() && dq.peek() <= i - k) dq.poll();
            while (!dq.isEmpty() && a[dq.peekLast()] <= a[i]) dq.pollLast();
            dq.offer(i);
            if (i >= k - 1) res[idx++] = a[dq.peek()];
        }
        return res;
    }

    public static void main(String[] args) {
        int[] arr = {1, 3, -1, -3, 5, 3, 6, 7};
        int k = 3;

        int[] ans = maxSub(arr, k);
        System.out.println(Arrays.toString(ans));
    }
}

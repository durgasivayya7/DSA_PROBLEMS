import java.util.*;

public class ActivitySelection2 {

    public static int maxActivities(int start[], int finish[], int n) {
        PriorityQueue<int[]> pq = new PriorityQueue<>((x, y) -> x[1] - y[1]);

        for (int i = 0; i < n; i++) {
            pq.add(new int[]{start[i], finish[i]});
        }

        int ans = 0, ftime = -1;

        while (!pq.isEmpty()) {
            int z[] = pq.poll();
            if (z[0] >= ftime) {
                ans++;
                ftime = z[1];
            }
        }

        return ans;
    }

    public static void main(String[] args) {

        int s[] = {1, 3, 0, 5, 8, 5};
        int f[] = {2, 4, 6, 7, 9, 9};
        int n = s.length;

        System.out.println(maxActivities(s, f, n));
    }
}

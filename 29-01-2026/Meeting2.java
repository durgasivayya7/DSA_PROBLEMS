import java.util.*;

public class Meeting2 {
    public static void main(String[] args) {

        
        int[] s = {1, 3, 0, 5, 8, 5};
        int[] e = {2, 4, 6, 7, 9, 9};

        int n = s.length;

        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (a, b) -> a[1] - b[1]
        );

        for (int i = 0; i < n; i++)
            pq.add(new int[]{s[i], e[i]});

        int ans = 0;
        int last = -1;

        while (!pq.isEmpty()) {
            int[] curr = pq.poll();

            if (curr[0] >= last) {
                ans++;
                last = curr[1];
            }
        }

        System.out.println(ans);
    }
}

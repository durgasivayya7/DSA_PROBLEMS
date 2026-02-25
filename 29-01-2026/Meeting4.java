import java.util.*;

class Meet {
    int s, e;

    Meet(int s, int e) {
        this.s = s;
        this.e = e;
    }
}

public class Meeting4 {
    public static void main(String[] args) {

      
        int[] start = {1, 3, 0, 5, 8, 5};
        int[] end   = {2, 4, 6, 7, 9, 9};

        int n = start.length;

        PriorityQueue<Meet> pq =
            new PriorityQueue<>((a, b) -> a.e - b.e);

        for (int i = 0; i < n; i++) {
            pq.add(new Meet(start[i], end[i]));
        }

        int ans = 0;
        int last = Integer.MIN_VALUE;

        while (!pq.isEmpty()) {
            Meet m = pq.poll();

            if (m.s >= last) {
                ans++;
                last = m.e;
            }
        }

        System.out.println(ans);
    }
}

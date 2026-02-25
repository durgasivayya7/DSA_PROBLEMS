import java.util.*;

public class GoldCoin {

    public static void main(String[] args) {

        int coins[] = {2, 7, 4, 1, 8, 1};
        int n = coins.length;

        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());

        for (int i = 0; i < n; i++) {
            pq.add(coins[i]);
        }

        while (pq.size() > 1) {
            int v1 = pq.poll();
            int v2 = pq.poll();

            if (v1 != v2) {
                pq.add(Math.abs(v1 - v2));
            }
        }

        System.out.println(pq.isEmpty() ? 0 : pq.poll());
    }
}

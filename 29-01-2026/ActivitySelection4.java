import java.util.*;

class Activity {
    int stime, ftime;

    Activity(int stime, int ftime) {
        this.stime = stime;
        this.ftime = ftime;
    }
}

public class ActivitySelection4 {

    public static void main(String[] args) {

        int s[] = {1, 3, 0, 5, 8, 5};
        int f[] = {2, 4, 6, 7, 9, 9};
        int n = s.length;

        PriorityQueue<Activity> pq =
                new PriorityQueue<>((x, y) -> x.ftime - y.ftime);

        for (int i = 0; i < n; i++) {
            pq.add(new Activity(s[i], f[i]));
        }

        int ans = 0;
        int lastF = -1;

        while (!pq.isEmpty()) {
            Activity curr = pq.poll();
            if (curr.stime >= lastF) {
                ans++;
                lastF = curr.ftime;
            }
        }

        System.out.println(ans);
    }
}

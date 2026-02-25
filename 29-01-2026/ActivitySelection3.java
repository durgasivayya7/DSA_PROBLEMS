import java.util.*;

class Activity {
    int stime, ftime;
    Activity(int s, int f) {
        stime = s;
        ftime = f;
    }
}

public class ActivitySelection3 {

    public static void main(String[] args) {

        int s[] = {1, 3, 0, 5, 8, 5};
        int f[] = {2, 4, 6, 7, 9, 9};
        int n = s.length;

        Activity a[] = new Activity[n];

        for (int i = 0; i < n; i++) {
            a[i] = new Activity(s[i], f[i]);
        }

        Arrays.sort(a, (x, y) -> x.ftime - y.ftime);

        int ans = 1, j = 0;

        for (int i = 1; i < n; i++) {
            if (a[i].stime >= a[j].ftime) {
                ans++;
                j = i;
            }
        }

        System.out.println(ans);
    }
}

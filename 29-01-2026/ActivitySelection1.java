import java.util.*;

public class ActivitySelection1 {

    public static int maxActivities(int start[], int finish[], int n) {
        int a[][] = new int[n][2];

        for (int i = 0; i < n; i++) {
            a[i][0] = start[i];
            a[i][1] = finish[i];
        }

        Arrays.sort(a, (x, y) -> x[1] - y[1]);

        int ans = 1, j = 0;

        for (int i = 1; i < n; i++) {
            if (a[i][0] >= a[j][1]) {
                ans++;
                j = i;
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

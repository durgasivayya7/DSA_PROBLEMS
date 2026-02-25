import java.util.*;

public class Meeting1 {

    public static void main(String[] args) {

        int start[] = {1, 3, 0, 5, 8, 5};
        int end[]   = {2, 4, 6, 7, 9, 9};
        int n = start.length;

        int m[][] = new int[n][2];

        for (int i = 0; i < n; i++) {
            m[i][0] = start[i];
            m[i][1] = end[i];
        }

        Arrays.sort(m, (a, b) -> a[1] - b[1]);

        int ans = 1;
        int last = m[0][1];

        for (int i = 1; i < n; i++) {
            if (m[i][0] > last) {
                ans++;
                last = m[i][1];
            }
        }

        System.out.println(ans);
    }
}

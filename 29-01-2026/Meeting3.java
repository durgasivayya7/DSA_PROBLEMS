import java.util.*;

class Meet {
    int s, e;

    Meet(int start, int end) {
        s = start;
        e = end;
    }
}

public class Meeting3 {
    public static void main(String[] args) {

       
        int[] s = {1, 3, 0, 5, 8, 5};
        int[] e = {2, 4, 6, 7, 9, 9};

        int n = s.length;

        if (n == 0) {
            System.out.println(0);
            return;
        }

        Meet[] arr = new Meet[n];

        for (int i = 0; i < n; i++)
            arr[i] = new Meet(s[i], e[i]);

      
        Arrays.sort(arr, (a, b) -> a.e - b.e);

        int ans = 1;
        int last = arr[0].e;

        for (int i = 1; i < n; i++) {
            if (arr[i].s >= last) {
                ans++;
                last = arr[i].e;
            }
        }

        System.out.println(ans);
    }
}

import java.util.*;

public class MiceHoles {
    public static void main(String[] args) {

        int[] m = {4, -4, 2};
        int[] h = {4, 0, 5};

        int n = m.length;

        Arrays.sort(m);
        Arrays.sort(h);

        int maxTime = 0;

        for(int i = 0; i < n; i++)
            maxTime = Math.max(maxTime, Math.abs(m[i] - h[i]));

        System.out.println(maxTime);
    }
}

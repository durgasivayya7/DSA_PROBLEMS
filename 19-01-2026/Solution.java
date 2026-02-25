import java.util.*;

public class Solution {
    public static void main(String[] args) {

        int[] arr = {900, 940, 950, 1100, 1500, 1800};
        int[] dep = {910, 1200, 1120, 1130, 1900, 2000};

        Arrays.sort(arr);
        Arrays.sort(dep);

        int n = arr.length;
        int i = 0, j = 0, plat = 0, ans = 0;

        while (i < n && j < n) {
            if (arr[i] <= dep[j]) {
                plat++;
                ans = Math.max(ans, plat);
                i++;
            } else {
                plat--;
                j++;
            }
        }

        System.out.println(ans);
    }
}

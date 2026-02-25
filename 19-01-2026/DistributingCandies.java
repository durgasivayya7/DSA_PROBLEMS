import java.util.*;

public class DistributingCandies {
    public static void main(String[] args) {

        int[] ratings = {1, 0, 2};   
        int n = ratings.length;

        int[] candy = new int[n];
        Arrays.fill(candy, 1);

        for (int i = 1; i < n; i++) {
            if (ratings[i] > ratings[i - 1]) {
                candy[i] = candy[i - 1] + 1;
            }
        }

        for (int i = n - 2; i >= 0; i--) {
            if (ratings[i] > ratings[i + 1]) {
                candy[i] = Math.max(candy[i], candy[i + 1] + 1);
            }
        }

        long sum = 0;
        for (int x : candy) sum += x;

        System.out.println(sum);
    }
}

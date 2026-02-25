import java.util.*;

public class PolicemenCatchThieves {
    public static void main(String[] args) {

        char[] arr = {'P', 'T', 'T', 'P', 'T'};  
        int k = 2;

        ArrayList<Integer> police = new ArrayList<>();
        ArrayList<Integer> thief = new ArrayList<>();

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == 'P') police.add(i);
            else thief.add(i);
        }

        int i = 0, j = 0, caught = 0;

        while (i < police.size() && j < thief.size()) {
            int p = police.get(i);
            int t = thief.get(j);

            if (Math.abs(p - t) <= k) {
                caught++;
                i++;
                j++;
            } else if (p < t) {
                i++;
            } else {
                j++;
            }
        }

        System.out.println(caught);
    }
}

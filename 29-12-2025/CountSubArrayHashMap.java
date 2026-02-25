import java.util.*;

public class CountSubArrayHashMap {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        System.out.print("n = ");
        int n = sc.nextInt();
        int arr[] = new int[n];
        System.out.print("arr = ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.print("target = ");
        int target = sc.nextInt();
        HashMap<Integer, Integer> hm = new HashMap<>();
        int psum = 0, c = 0;
        for (int i = 0; i < n; i++) {
            psum += arr[i];
            if (psum == target) {
                c++;
            }
            if (hm.containsKey(psum - target)) {
                c += hm.get(psum - target);
            }
            hm.put(psum, hm.getOrDefault(psum, 0) + 1);
        }
        System.out.println();
        System.out.println(c);
        sc.close();
    }
}
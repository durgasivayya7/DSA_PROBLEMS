import java.util.
public class Main {
    public static void main(String[] args) {
        int[] arr = {1, 2, 2, 3, 1, 4, 5, 2, 3, 1};
        int k = 2;
        Map<Integer, Integer> freqMap = new HashMap<>();
        LinkedHashSet<Integer> result = new LinkedHashSet<>();
        for (int num : arr) {
            freqMap.put(num, freqMap.getOrDefault(num, 0) + 1);
        }
        for (int num : arr) {
            if (freqMap.get(num) == k) {
                result.add(num);
            }
        }
        System.out.println("Elements occurring exactly " + k + " times:");
        for (int num : result) {
            System.out.println(num);
        }
    }
}
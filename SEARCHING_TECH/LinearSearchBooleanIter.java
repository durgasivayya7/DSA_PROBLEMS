public class LinearSearchBooleanIter {
    public static boolean search(int[] arr, int key) {
        for (int v : arr) if (v == key) return true;
        return false;
    }
}

public class GCDArray {

    public static int gcd(int a, int b) {
        if (b == 0) return a;
        return gcd(b, a % b);
    }

    public static int findGCD(int[] arr) {
        int result = arr[0];
        for (int i = 1; i < arr.length; i++) {
            result = gcd(result, arr[i]);
        }
        return result;
    }

    public static void main(String[] args) {
        int[] numbers = {24, 36, 48, 60};
        System.out.println("GCD of array: " + findGCD(numbers));
    }
}

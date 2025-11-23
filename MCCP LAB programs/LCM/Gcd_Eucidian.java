
package GCD;

public class Gcd_Eucidian {
    public static int fGCD(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }
}

import java.util.*;

public class Swaptech7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Integer> list = new ArrayList<>();

        System.out.print("Enter a: ");
        list.add(sc.nextInt());
        System.out.print("Enter b: ");
        list.add(sc.nextInt());

        Collections.swap(list, 0, 1);

        System.out.println("After Swap: a = " + list.get(0) + ", b = " + list.get(1));
        sc.close();
    }
}

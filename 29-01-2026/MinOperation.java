public class MinOperation {

    public static void main(String[] args) {

     
        int n = 5;

        int count = 0;

        while (n > 0) {
            if (n % 2 == 0)
                n /= 2;
            else
                n -= 1;

            count++;
        }

        System.out.println(count);
    }
}

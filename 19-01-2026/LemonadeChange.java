public class LemonadeChange {
    public static void main(String[] args) {

        int[] bills = {5, 5, 5, 10, 20};   
        int five = 0, ten = 0;
        boolean ok = true;

        for (int b : bills) {
            if (b == 5) {
                five++;
            } else if (b == 10) {
                if (five == 0) ok = false;
                else {
                    five--;
                    ten++;
                }
            } else {
                if (ten > 0 && five > 0) {
                    ten--;
                    five--;
                } else if (five >= 3) {
                    five -= 3;
                } else {
                    ok = false;
                }
            }
        }

        System.out.println(ok);
    }
}

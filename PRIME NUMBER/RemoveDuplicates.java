import java.util.HashSet;

public class RemoveDuplicates {
    HashSet<String> set = new HashSet<String>();

    public void removeDuplicates(String str) {
        String[] arr = str.split(" ");
        for (String s : arr) {
            set.add(s);
        }
        System.out.println(set);
    }

    public static void main(String[] args) {
        RemoveDuplicates obj = new RemoveDuplicates();
        obj.removeDuplicates("this is a test this is only a test");
    }
}

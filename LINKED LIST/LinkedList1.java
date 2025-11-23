import java.util.LinkedList;

public class LinkedList1 {
    public static void main(String[] args) {
      
        LinkedList<String> size = new LinkedList<>();

        size.add("Andriod");
        size.add("flutter");
        size.add("figma");
        size.add("mongoDB");

    
        System.out.println("LinkedList elements:");
        for (int i = 0; i < size.size(); i++) {
            System.out.println(size.get(i));
        }
    }
}

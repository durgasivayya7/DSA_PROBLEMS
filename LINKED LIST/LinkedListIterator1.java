import java.util.LinkedList;
import java.util.ListIterator;

public class LinkedListIterator1 {
    public static void main(String[] args) {

        LinkedList<String> list = new LinkedList<>();

        list.add("Android");
        list.add("Flutter");
        list.add("Figma");
        list.add("MongoDB");

        System.out.println("Traversing LinkedList using ListIterator:");

        ListIterator<String> listIterator = list.listIterator();

        while (listIterator.hasNext()) {
            String item = listIterator.next();
            System.out.println(item);
        }

        // Optional: Traverse in reverse direction
        System.out.println("\nReverse Traversal:");
        while (listIterator.hasPrevious()) {
            String item = listIterator.previous();
            System.out.println(item);
        }
    }
}


import java.util.LinkedList;
import java.util.Iterator;

public class LinkedListIterator {
    public static void main(String[] args) {

        LinkedList<String> list = new LinkedList<>();

        list.add("Android");
        list.add("Flutter");
        list.add("Figma");
        list.add("MongoDB");

        System.out.println("LinkedList elements (using Iterator):");

        Iterator<String> iterator = list.iterator();
        while (iterator.hasNext()) {
            String element = iterator.next();
            System.out.println(element);
        }
    }
}


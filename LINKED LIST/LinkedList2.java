import java.util.LinkedList;

public class LinkedList2 {
    public static void main(String[] args) {
        
        LinkedList<String> size = new LinkedList<>();

        size.add("Android");
        size.add("Flutter");
        size.add("Figma");
        size.add("MongoDB");

        System.out.println("LinkedList elements (using for-each loop):");
        for (String tech : size) {
            System.out.println(tech);
        }
    }
}

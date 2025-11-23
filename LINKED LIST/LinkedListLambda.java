import java.util.LinkedList;

public class LinkedListLambda {
    public static void main(String[] args) {

        LinkedList<String> tool = new LinkedList<>();

        tool.add("Android");
        tool.add("Flutter");
        tool.add("Figma");
        tool.add("MongoDB");

        System.out.println("Traversing LinkedList using lambda expression:");

        tool.forEach(item -> System.out.println(item));
    }
}

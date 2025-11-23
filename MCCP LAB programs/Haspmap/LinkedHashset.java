import java.util.LinkedHashSet;
 class LinkedHashset {
    public static void main(String[] args) {
        LinkedHashSet<Student> students = new LinkedHashSet<>();
        students.add(new Student(1, "Alice", "CS", 3.5, 450));
        students.add(new Student(2, "Bob", "IT", 3.8, 480));
        students.add(new Student(3, "Charlie", "EE", 3.2, 400));

        // Example usage of comparators
        List<Student> studentList = new ArrayList<>(students);
        Collections.sort(studentList, new AseSortByROllno());
        System.out.println("Sorted by Roll No (Ascending): " + studentList);

        Collections.sort(studentList, new DeSortByRollno());
        System.out.println("Sorted by Roll No (Descending): " + studentList);
    }   
    
}

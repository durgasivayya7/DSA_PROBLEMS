import java.util.Scanner;

class Node {
    int data;
    Node next;
    Node(int x) {
        data = x;
        next = null;
    }
}

public class MDLL {
    static Node head = null;

    static void insertBegin(int x) {
        Node p = new Node(x);
        if (head != null) p.next = head;
        head = p;
    }

    static void insertLast(int x) {
        Node p = new Node(x);
        if (head == null) {
            head = p;
        } else {
            Node p1 = head;
            while (p1.next != null) p1 = p1.next;
            p1.next = p;
        }
    }

    static void deleteBegin() {
        if (head != null) head = head.next;
    }

    static void traversal() {
        Node p = head;
        while (p != null) {
            System.out.print(p.data + " -> ");
            p = p.next;
        }
        System.out.println("null");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("\n1. Insert 2. Delete 3. Traversal 4. Exit");
            int choice = sc.nextInt();
            if (choice == 4) break;
            if (choice == 1) {
                int val = sc.nextInt();
                insertLast(val);
            } else if (choice == 2) {
                deleteBegin();
            } else if (choice == 3) {
                traversal();
            }
        }
    }
}
import java.util.Scanner;

class Node {
    int data;
    Node next;
    Node(int d) {
        data = d;
        next = null;
    }
}

public class Recursion {
    public static int getLength(Node head) {
        return getRec(head, 0);
    }

    public static int getRec(Node node, int c) {
        if (node == null) return c;
        return getRec(node.next, c + 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Node head = null, temp = null;

        System.out.print("Enter the number of nodes: ");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            System.out.print("Enter data for node " + (i + 1) + ": ");
            int val = sc.nextInt();
            Node newNode = new Node(val);

            if (head == null) {
                head = newNode;
                temp = head;
            } else {
                temp.next = newNode;
                temp = temp.next;
            }
        }

        int length = getLength(head);
        System.out.println("\n--- Results ---");
        System.out.println("The total length of the linked list is: " + length);
    }
}
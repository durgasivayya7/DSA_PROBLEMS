import java.util.Scanner;

class Node {
    int data;
    Node next;
    Node(int d) {
        data = d;
        next = null;
    }
}

public class Recursion2 {
    static Node head = null;

    public static Node moveLastToFrontRecursive(Node curr, Node prev) {
        if (head == null || head.next == null) {
            return head;
        }
        if (curr.next == null) {
            prev.next = null;
            curr.next = head;
            head = curr;
            return head;
        }
        return moveLastToFrontRecursive(curr.next, curr);
    }

    public static void display(Node h) {
        Node temp = h;
        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.println("null");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Node temp = null;

        System.out.print("Enter the number of nodes: ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("List is empty.");
            return;
        }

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

        System.out.print("\nBefore: ");
        display(head);

        head = moveLastToFrontRecursive(head, null);

        System.out.print("After: ");
        display(head);
    }
}
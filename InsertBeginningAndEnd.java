import java.util.Scanner;

public class InsertBeginningAndEnd {
    static class Node {
        int data;
        Node prev;
        Node next;

        Node(int data) {
            this.data = data;
        }
    }

    static Node insertAtBeginning(Node head, int value) {
        Node newNode = new Node(value);
        newNode.next = head;

        if (head != null) {
            head.prev = newNode;
        }

        return newNode;
    }

    static Node insertAtEnd(Node head, int value) {
        Node newNode = new Node(value);

        if (head == null) {
            return newNode;
        }

        Node current = head;
        while (current.next != null) {
            current = current.next;
        }

        current.next = newNode;
        newNode.prev = current;
        return head;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        Node head = null;
        Node tail = null;

        for (int i = 0; i < n; i++) {
            Node newNode = new Node(sc.nextInt());

            if (head == null) {
                head = newNode;
                tail = newNode;
            } else {
                tail.next = newNode;
                newNode.prev = tail;
                tail = newNode;
            }
        }

        int beginningValue = sc.nextInt();
        int endingValue = sc.nextInt();

        head = insertAtBeginning(head, beginningValue);
        head = insertAtEnd(head, endingValue);

        Node current = head;
        while (current != null) {
            System.out.print(current.data);
            if (current.next != null) {
                System.out.print(" ");
            }
            current = current.next;
        }
        System.out.println();

        sc.close();
    }
}

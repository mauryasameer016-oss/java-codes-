import java.util.Scanner;

public class InsertAfterIndex {
    static class Node {
        int data;
        Node prev;
        Node next;

        Node(int data) {
            this.data = data;
        }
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

        int index = sc.nextInt();
        int value = sc.nextInt();

        if (index < 0 || index >= n) {
            System.out.println("Invalid index");
        } else {
            Node current = head;
            for (int i = 0; i < index; i++) {
                current = current.next;
            }

            Node newNode = new Node(value);
            newNode.next = current.next;
            newNode.prev = current;

            if (current.next != null) {
                current.next.prev = newNode;
            }

            current.next = newNode;

            current = head;
            while (current != null) {
                System.out.print(current.data);
                if (current.next != null) {
                    System.out.print(" ");
                }
                current = current.next;
            }
            System.out.println();
        }

        sc.close();
    }
}

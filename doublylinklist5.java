
import java.util.Scanner;

class Node5 {
    int data;
    Node5 prev, next;

    Node5(int data) {
        this.data = data;
        this.prev = null;
        this.next = null;
    }
}

public class doublylinklist5 {

    // Method to reverse doubly linked list
    static Node5 reverse(Node5 head) {

        Node5 current = head;
        Node5 temp = null;

        while (current != null) {

            // Swap prev and next
            temp = current.prev;
            current.prev = current.next;
            current.next = temp;

            // Move to next node in original list
            current = current.prev;
        }

        // Update head
        if (temp != null) {
            head = temp.prev;
        }

        return head;
    }

    // Display list from head to tail
    static void printForward(Node5 head) {

        Node5 current = head;

        while (current != null) {
            System.out.print(current.data + " ");
            current = current.next;
        }

        System.out.println();
    }

    // Display list from tail to head
    static void printBackward(Node5 head) {

        if (head == null) {
            return;
        }

        Node5 current = head;

        // Move to tail
        while (current.next != null) {
            current = current.next;
        }

        // Print backward
        while (current != null) {
            System.out.print(current.data + " ");
            current = current.prev;
        }

        System.out.println();
    }

    public static void main(String[] args) {

       int n=5;

        // Read number of nodes
     
        Node5 head = null;
        Node5 tail = null;

        // Create doubly linked list
        

        for (int i = 1; i<=n; i++) {

           

            Node5 newNode = new Node5(i);

            if (head == null) {
                head = newNode;
                tail = newNode;
            } else {
                tail.next = newNode;
                newNode.prev = tail;
                tail = newNode;
            }
        }

        // Display original list
        System.out.println("Original list:");
        printForward(head);

        // Reverse the list
        head = reverse(head);

        // Display reversed list
        System.out.println("Reversed list (head to tail):");
        printForward(head);

        // Display reversed list backward
        System.out.println("Reversed list (tail to head):");
        printBackward(head);

  
    }
}

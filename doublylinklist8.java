
import java.util.*;

class Node8 {
    int data;
    Node8 prev, next;

    Node8(int data) {
        this.data = data;
        this.prev = null;
        this.next = null;
    }
}

public class doublylinklist8 {

    // Method to check palindrome
    static boolean isPalindrome(Node8 head) {

        if (head == null) {
            return true;
        }

        Node8 left = head;
        Node8 right = head;

        // Move right pointer to the last node
        while (right.next != null) {
            right = right.next;
        }

        // Compare values from both ends
        while (left != right && left.prev != right) {

            if (left.data != right.data) {
                return false;
            }

            left = left.next;
            right = right.prev;
        }

        return true;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Read number of nodes
        int n = sc.nextInt();

        Node8 head = null;
        Node8 tail = null;

        // Create doubly linked list
        for (int i = 0; i <=n; i++) {

            int value = sc.nextInt();

            Node8 newNode = new Node8(value);

            if (head == null) {
                head = newNode;
                tail = newNode;
            } else {
                tail.next = newNode;
                newNode.prev = tail;
                tail = newNode;
            }
        }

        // Check palindrome
        if (isPalindrome(head)) {
            System.out.println("Yes");
        } else {
            System.out.println("No");
        }

        sc.close();
    }
}
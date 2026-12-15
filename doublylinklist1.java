import java.util.*;
class Node {
    int val;
    Node next;
    Node prev;
}

public class doublylinklist4 {
    public static void main(String[] args) {
        int n = 5;

       
        Node head = null;
        Node tail = null;


        for (int i = 1; i <= n; i++) {
            Node newNode = new Node();
            newNode.val = i * 10;

            if (head == null) {
                head = newNode;
                tail = newNode;
            } else {
                tail.next = newNode;
                newNode.prev = tail;
                tail = newNode;
            }
        }
    }
        }

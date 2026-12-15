
import java.util.*;

class Node9 {

    int data;
    Node9 prev, next;

    Node9(int data) {
        this.data = data;
        this.prev = null;
        this.next = null;
    }
}

public class doublylinklist9 {

    
    static void findPairs(Node9 head, int target) {

        if (head == null) {
            System.out.println("-1");
            return;
        }

        Node9 left = head;
        Node9 right = head;

     
        while (right.next != null) {
            right = right.next;
        }

        boolean found = false;

        
        while (left != right && left.prev != right) {

            int sum = left.data + right.data;

            if (sum == target) {

                System.out.println(left.data + " " + right.data);

                found = true;

                left = left.next;
                right = right.prev;

            } else if (sum < target) {

           
                left = left.next;

            } else {

  
                right = right.prev;
            }
        }

        if (!found) {
            System.out.println("-1");
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        
        int n = sc.nextInt();

        Node9 head = null;
        Node9 tail = null;


        for (int i = 0; i < n; i++) {

            int value = sc.nextInt();

            Node9 newNode = new Node9(value);

            if (head == null) {
                head = newNode;
                tail = newNode;
            } else {

                tail.next = newNode;
                newNode.prev = tail;
                tail = newNode;
            }
        }


        int target = sc.nextInt();


        findPairs(head, target);

        sc.close();
    }
}

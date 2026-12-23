package Queueee;
import java.util.Scanner;
public class Operation {
    static class Node {
        int data;
        Node next;
        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }
    // Queue class
    static class MyQueue {
        Node front = null;
        Node rear = null;
        int size = 0;
        // Add element at rear
        public void add(int val) {
            Node newNode = new Node(val);
            if (front == null) {
                front = rear = newNode;
            } else {
                rear.next = newNode;
                rear = newNode;
            }
            size++;
        }

        // Remove element from front
        public int remove() {
            if (front == null) {
                System.out.println("Queue is empty!");
                return -1;
            }
            int val = front.data;
            front = front.next;
            if (front == null) {
                rear = null;
            }
            size--;
            return val;
        }

        // Peek front element
        public int peek() {
            if (front == null) {
                System.out.println("Queue is empty!");
                return -1;
            }
            return front.data;
        }

        // Display queue
        public void display() {
            if (front == null) {
                System.out.println("Queue is empty!");
                return;
            }
            Node temp = front;
            System.out.print("Queue: ");
            while (temp != null) {
                System.out.print(temp.data + " ");
                temp = temp.next;
            }
            System.out.println();
        }

        // Insert at index
        public void insertAtIndex(int idx, int val) {
            if (idx < 0 || idx > size) {
                System.out.println("Invalid index!");
                return;
            }
            Node newNode = new Node(val);
            // Insert at beginning
            if (idx == 0) {
                newNode.next = front;
                front = newNode;
                if (rear == null) {
                    rear = newNode;
                }
            } else {
                Node temp = front;
                for (int i = 0; i < idx - 1; i++) {
                    temp = temp.next;
                }
                newNode.next = temp.next;
                temp.next = newNode;
                if (newNode.next == null) {
                    rear = newNode;
                }
            }

            size++;

            System.out.println("Element inserted successfully.");
        }

        // Remove at index
        public int removeAtIndex(int idx) {
            if (idx < 0 || idx >= size) {
                System.out.println("Invalid index!");
                return -1;
            }
            int val;
            // Remove first node
            if (idx == 0) {
                val = front.data;
                front = front.next;
                if (front == null) {
                    rear = null;
                }
            } else {
                Node temp = front;
                for (int i = 0; i < idx - 1; i++) {
                    temp = temp.next;
                }
                val = temp.next.data;
                temp.next = temp.next.next;
                if (temp.next == null) {
                    rear = temp;
                }
            }
            size--;
            return val;
        }

        // Peek at index
        public int peekAtIndex(int idx) {
            if (idx < 0 || idx >= size) {
                System.out.println("Invalid index!");
                return -1;
            }
            Node temp = front;
            for (int i = 0; i < idx; i++) {
                temp = temp.next;
            }
            return temp.data;
        }
        public int size() {
            return size;
        }
        public boolean isEmpty() {
            return front == null;
        }
    }
    // Main method
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        MyQueue q = new MyQueue();
        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();
        System.out.println("Enter queue elements:");
        for (int i = 0; i < n; i++) {
            q.add(sc.nextInt());
        }
        q.display();
        // Insertion
        System.out.print("Enter insertion index: ");
        int idx = sc.nextInt();
        System.out.print("Enter value to insert: ");
        int val = sc.nextInt();
        q.insertAtIndex(idx, val);
        q.display();
        // Removal
        System.out.print("Enter removal index: ");
        int idx1 = sc.nextInt();
        int removed = q.removeAtIndex(idx1);
        if (removed != -1) {
            System.out.println("Removed element: " + removed);
        }
        q.display();
        // Peek at index
        System.out.print("Enter index to peek: ");
        int idx2 = sc.nextInt();
        if (idx2 >= 0 && idx2 < q.size()) {
            System.out.println(
                "Element at index " + idx2 + ": " +
                q.peekAtIndex(idx2)
            );
        } else {
            System.out.println("Invalid index!");
        }
        // Normal queue peek
        System.out.println("Front element: " + q.peek());
        System.out.println("Final queue:");
        q.display();
    }
}

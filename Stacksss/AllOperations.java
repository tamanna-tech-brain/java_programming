package Stacksss;

import java.util.Scanner;
import java.util.Stack;
public class AllOperations {
    // 1. Push - Add element at top
    public static void push(Stack<Integer> st, int ele) {
        st.push(ele);
        System.out.println(ele + " pushed into stack");
    }

    // 2. Pop - Remove top element
    public static void pop(Stack<Integer> st) {
        if (st.isEmpty()) {
            System.out.println("Stack is empty");
            return;
        }

        System.out.println("Removed: " + st.pop());
    }

    // 3. Peek - View top element
    public static void peek(Stack<Integer> st) {
        if (st.isEmpty()) {
            System.out.println("Stack is empty");
            return;
        }

        System.out.println("Top element: " + st.peek());
    }

    // 4. Traverse - Display all elements
    public static void traverse(Stack<Integer> st) {
        if (st.isEmpty()) {
            System.out.println("Stack is empty");
            return;
        }

        System.out.println("Stack elements (top to bottom):");

        for (int i = st.size() - 1; i >= 0; i--) {
            System.out.println(st.get(i));
        }
    }

    // 5. Add element at any position
    // Position 0 means bottom, size means top
    public static void addAtPosition(Stack<Integer> st, int ele, int pos) {

        if (pos < 0 || pos > st.size()) {
            System.out.println("Invalid position");
            return;
        }

        Stack<Integer> temp = new Stack<>();

        // Remove elements until required position
        while (st.size() > pos) {
            temp.push(st.pop());
        }

        // Insert new element
        st.push(ele);

        // Restore remaining elements
        while (!temp.isEmpty()) {
            st.push(temp.pop());
        }

        System.out.println(ele + " added at position " + pos);
    }

    // 6. Remove element from any position
    // Position 0 means bottom, size-1 means top
    public static void removeAtPosition(Stack<Integer> st, int pos) {

        if (pos < 0 || pos >= st.size()) {
            System.out.println("Invalid position");
            return;
        }

        Stack<Integer> temp = new Stack<>();

        // Move elements above required position
        while (st.size() - 1 > pos) {
            temp.push(st.pop());
        }

        // Remove required element
        int removed = st.pop();

        // Restore remaining elements
        while (!temp.isEmpty()) {
            st.push(temp.pop());
        }

        System.out.println("Removed element: " + removed);
    }

    // 7. Reverse stack
    public static void reverse(Stack<Integer> st) {

        Stack<Integer> temp = new Stack<>();

        while (!st.isEmpty()) {
            temp.push(st.pop());
        }

        while (!temp.isEmpty()) {
            st.push(temp.pop());
        }

        System.out.println("Stack reversed");
    }

    // Main method
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Stack<Integer> st = new Stack<>();

        int choice;

        do {
            System.out.println("\n----- STACK OPERATIONS -----");
            System.out.println("1. Push");
            System.out.println("2. Pop");
            System.out.println("3. Peek");
            System.out.println("4. Traverse");
            System.out.println("5. Add at any position");
            System.out.println("6. Remove at any position");
            System.out.println("7. Reverse Stack");
            System.out.println("8. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter element: ");
                    int ele = sc.nextInt();
                    push(st, ele);
                    break;

                case 2:
                    pop(st);
                    break;

                case 3:
                    peek(st);
                    break;

                case 4:
                    traverse(st);
                    break;

                case 5:
                    System.out.print("Enter element: ");
                    int value = sc.nextInt();

                    System.out.print("Enter position: ");
                    int pos = sc.nextInt();

                    addAtPosition(st, value, pos);
                    break;

                case 6:
                    System.out.print("Enter position: ");
                    int position = sc.nextInt();

                    removeAtPosition(st, position);
                    break;

                case 7:
                    reverse(st);
                    break;

                case 8:
                    System.out.println("Program exited");
                    break;

                default:
                    System.out.println("Invalid choice");
            }

        } while (choice != 8);

        sc.close();
    }
}

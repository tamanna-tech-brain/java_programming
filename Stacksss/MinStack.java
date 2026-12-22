
package Stacksss;

import java.util.Scanner;
import java.util.Stack;

public class MinStack {

    Stack<Integer> st;
    Stack<Integer> minSt;

    public MinStack() {
        st = new Stack<>();
        minSt = new Stack<>();
    }

    public void push(int val) {

        st.push(val);

        if (minSt.size() == 0 || val < minSt.peek()) {
            minSt.push(val);
        } else {
            minSt.push(minSt.peek());
        }
    }

    public void pop() {

        if (st.size() > 0) {
            st.pop();
            minSt.pop();
            System.out.println("Element popped successfully.");
        } else {
            System.out.println("Stack is empty!");
        }
    }

    public int top() {

        if (st.size() == 0) {
            System.out.println("Stack is empty!");
            return -1;
        }

        return st.peek();
    }

    public int getMin() {

        if (minSt.size() == 0) {
            System.out.println("Stack is empty!");
            return -1;
        }

        return minSt.peek();
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        MinStack obj = new MinStack();

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        System.out.println("Enter " + n + " stack elements:");

        for (int i = 0; i < n; i++) {
            int val = sc.nextInt();
            obj.push(val);
        }

        System.out.println("Stack: " + obj.st);
        System.out.println("Minimum Stack: " + obj.minSt);

        System.out.println("Top element: " + obj.top());
        System.out.println("Minimum element: " + obj.getMin());

        System.out.print("Enter number of elements to pop: ");
        int k = sc.nextInt();

        for (int i = 0; i < k; i++) {
            obj.pop();
        }

        System.out.println("Stack after pop: " + obj.st);
        System.out.println("Minimum after pop: " + obj.getMin());

        sc.close();
    }
}

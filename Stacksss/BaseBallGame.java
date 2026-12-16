package Stacksss;

import java.util.Scanner;
import java.util.Stack;

public class BaseBallGame {
    public static int calPoints(String[] arr) {
        int n = arr.length;
        Stack<Integer> st = new Stack<>();
        for(int i =0; i<n; i++){
            String s = arr[i];
            if(s.equals("C")) st.pop();
            else if(s.equals("D")) st.push(2*st.peek());
            else if(s.equals("+")){
                int top = st.pop();
                int secondTop = st.peek();
                int sum = top + secondTop;
                st.push(top);
                st.push(sum);
            }
            else st.push(Integer.parseInt(s));
        }
        int sum = 0;
        while(st.size()>0){
            sum += st.pop();
        }
        return sum;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of operations: ");
        int n = sc.nextInt();
        String[] arr = new String[n];
        System.out.println("Enter operations (number, C, D, +):");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.next();
        }
        int result = calPoints(arr);
        System.out.println("Total Score: " + result);
    }
}

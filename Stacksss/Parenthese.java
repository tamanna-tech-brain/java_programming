
package Stacksss;

import java.util.Stack;

public class Parenthese {

    public static void main(String[] args) {

        String s = "{[()]}";

        if (isBalanced(s)) {
            System.out.println("Balanced");
        } else {
            System.out.println("Not Balanced");
        }
    }

    static boolean isBalanced(String s) {

        Stack<Character> st = new Stack<>();

        for (int i = 0; i < s.length(); i++) {

            char ch = s.charAt(i);

            // Opening brackets
            if (ch == '(' || ch == '{' || ch == '[') {
                st.push(ch);
            }

            // Closing brackets
            else if (ch == ')' || ch == '}' || ch == ']') {

                if (st.isEmpty()) {
                    return false;
                }

                char top = st.peek();

                if (sameStyle(top, ch)) {
                    st.pop();
                } else {
                    return false;
                }
            }

            else {
                return false;
            }
        }

        return st.isEmpty();
    }

    private static boolean sameStyle(char a, char b) {

        if (a == '(' && b == ')') return true;
        if (a == '[' && b == ']') return true;
        if (a == '{' && b == '}') return true;

        return false;
    }
}

package Stacksss;
import java.util.Stack;
public class Basic {
    public static void main(String[] args){
        Stack<String> st = new Stack<>();
        System.out.println(st.isEmpty());
        System.out.println(st.size()==0);
        st.push("Khushi");
        st.push("preet");
        st.push("kamini");
        st.push("arti");
        System.out.println(st.size());
        System.out.println(st);  
        st.pop();
        System.out.println(st+" "+st.size());
        System.out.println(st.peek());
        System.out.println(st.pop());  //it returns the topmost element then remove this
        String s = st.pop();
    }
}

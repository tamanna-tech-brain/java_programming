package stack;
import java.util.Stack;
public class Basic {
    public static void main(String[] args){
        Stack<String> st = new Stack<>();
        st.push("Khushi");
        st.push("preet");
        st.push("kamini");
        st.push("arti");
        System.out.println(st.size());
    }
}

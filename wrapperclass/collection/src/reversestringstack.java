import java.util.Stack;

public class reversestringstack {
    static void main(String[] args) {
        Stack st=new Stack();
        String s="Siddhant";

        StringBuilder sb=new StringBuilder();
        for(int i=0;i<s.length();i++){
            st.push(s.charAt(i));
        }
//        System.out.println(st);
//        sb.delete(0,sb.length());
//        int size=st.size();
        for(int i=0;i<s.length();i++){
            sb.append(st.pop());

        }
        System.out.println(sb.toString());

    }
}

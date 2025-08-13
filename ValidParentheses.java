import java.util.*;
public class ValidParentheses{
    static boolean ok(String s){
        Stack<Character>st=new Stack<>();
        for(char c:s.toCharArray()){
            if(c=='('||c=='{'||c=='[')st.push(c);
            else{
                if(st.isEmpty())return false;
                char t=st.pop();
                if(c==')'&&t!='(')return false;
                if(c=='}'&&t!='{')return false;
                if(c==']'&&t!='[')return false;
            }
        }
        return st.isEmpty();
    }
    public static void main(String[]args){
        System.out.println(ok("()[]{}"));
    }
}

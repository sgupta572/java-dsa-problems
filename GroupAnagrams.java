import java.util.*;
public class GroupAnagrams{
    static java.util.List<java.util.List<String>>grp(String[]a){
        java.util.Map<String,java.util.List<String>>m=new java.util.HashMap<>();
        for(String s:a){
            char[]c=s.toCharArray();java.util.Arrays.sort(c);String k=new String(c);
            m.computeIfAbsent(k,x->new java.util.ArrayList<>()).add(s);
        }
        return new java.util.ArrayList<>(m.values());
    }
    public static void main(String[]args){
        String[]w={"eat","tea","tan","ate","nat","bat"};System.out.println(grp(w));
    }
}

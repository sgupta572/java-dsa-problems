import java.util.*;
public class AnagramCheck{
    static boolean is(String a,String b){
        if(a.length()!=b.length())return false;
        int[]c=new int[26];
        for(char x:a.toCharArray())c[x-'a']++;
        for(char x:b.toCharArray())if(--c[x-'a']<0)return false;
        return true;
    }
    public static void main(String[]args){
        System.out.println(is("listen","silent"));
    }
}

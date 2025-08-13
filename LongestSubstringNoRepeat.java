import java.util.*;
public class LongestSubstringNoRepeat{
    static int len(String s){
        int ans=0,l=0;int[]m=new int[256];java.util.Arrays.fill(m,-1);
        for(int r=0;r<s.length();r++){l=Math.max(l,m[s.charAt(r)]+1);m[s.charAt(r)]=r;ans=Math.max(ans,r-l+1);}
        return ans;
    }
    public static void main(String[]args){
        System.out.println(len("abcabcbb"));
    }
}

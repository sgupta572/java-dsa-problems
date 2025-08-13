import java.util.*;
public class SpiralMatrix{
    static java.util.List<Integer>spr(int[][]m){
        java.util.List<Integer>r=new java.util.ArrayList<>();int t=0,b=m.length-1,l=0,ri=m[0].length-1;
        while(t<=b&&l<=ri){
            for(int j=l;j<=ri;j++)r.add(m[t][j]);t++;
            for(int i=t;i<=b;i++)r.add(m[i][ri]);ri--;
            if(t<=b)for(int j=ri;j>=l;j--)r.add(m[b][j]);b--;
            if(l<=ri)for(int i=b;i>=t;i--)r.add(m[i][l]);l++;
        }
        return r;
    }
    public static void main(String[]args){
        int[][]m={{1,2,3},{4,5,6},{7,8,9}};System.out.println(spr(m));
    }
}

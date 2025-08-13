import java.util.*;
public class CoinChange{
    static int cc(int[]c,int a){
        int[]d=new int[a+1];java.util.Arrays.fill(d,1<<30);d[0]=0;
        for(int x:c)for(int i=x;i<=a;i++)d[i]=Math.min(d[i],d[i-x]+1);
        return d[a]>=1<<30?-1:d[a];
    }
    public static void main(String[]args){
        int[]c={1,2,5};
        System.out.println(cc(c,11));
    }
}

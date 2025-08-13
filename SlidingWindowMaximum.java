import java.util.*;
public class SlidingWindowMaximum{
    static int[]max(int[]a,int k){
        int n=a.length;int[]r=new int[n-k+1];Deque<Integer>d=new ArrayDeque<>();
        for(int i=0;i<n;i++){
            if(!d.isEmpty()&&d.peekFirst()<=i-k)d.pollFirst();
            while(!d.isEmpty()&&a[d.peekLast()]<=a[i])d.pollLast();
            d.addLast(i);
            if(i>=k-1)r[i-k+1]=a[d.peekFirst()];
        }
        return r;
    }
    public static void main(String[]args){
        int[]a={1,3,-1,-3,5,3,6,7};int[]r=max(a,3);
        for(int x:r)System.out.print(x+" ");
    }
}

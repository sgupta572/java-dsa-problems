import java.util.*;
public class KthLargest{
    static int kth(int[]a,int k){
        PriorityQueue<Integer>p=new PriorityQueue<>();
        for(int x:a){p.offer(x);if(p.size()>k)p.poll();}
        return p.peek();
    }
    public static void main(String[]args){
        int[]a={3,2,1,5,6,4};
        System.out.println(kth(a,2));
    }
}

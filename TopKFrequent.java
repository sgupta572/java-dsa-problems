import java.util.*;
public class TopKFrequent{
    static int[]top(int[]a,int k){
        java.util.Map<Integer,Integer>m=new java.util.HashMap<>();
        for(int x:a)m.put(x,m.getOrDefault(x,0)+1);
        java.util.PriorityQueue<int[]>p=new java.util.PriorityQueue<>((x,y)->x[1]-y[1]);
        for(java.util.Map.Entry<Integer,Integer>e:m.entrySet()){p.offer(new int[]{e.getKey(),e.getValue()});if(p.size()>k)p.poll();}
        int[]r=new int[k];for(int i=k-1;i>=0;i--)r[i]=p.poll()[0];return r;
    }
    public static void main(String[]args){
        int[]a={1,1,1,2,2,3};int[]r=top(a,2);System.out.println(r[0]+","+r[1]);
    }
}

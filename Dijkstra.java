import java.util.*;
public class Dijkstra{
    static int[]dij(List<List<int[]>>g,int s){
        int n=g.size();int[]d=new int[n];Arrays.fill(d,1<<30);d[s]=0;
        PriorityQueue<int[]>pq=new PriorityQueue<>((x,y)->x[1]-y[1]);pq.add(new int[]{s,0});
        boolean[]v=new boolean[n];
        while(!pq.isEmpty()){
            int[]c=pq.poll();int u=c[0];if(v[u])continue;v[u]=true;
            for(int[]e:g.get(u)){int vtx=e[0],w=e[1];if(d[u]+w<d[vtx]){d[vtx]=d[u]+w;pq.add(new int[]{vtx,d[vtx]});}}
        }
        return d;
    }
    public static void main(String[]args){
        List<List<int[]>>g=new ArrayList<>();
        for(int i=0;i<5;i++)g.add(new ArrayList<>());
        g.get(0).add(new int[]{1,2});g.get(0).add(new int[]{2,5});
        g.get(1).add(new int[]{2,1});g.get(1).add(new int[]{3,2});
        g.get(2).add(new int[]{3,1});g.get(3).add(new int[]{4,3});
        int[]d=dij(g,0);for(int x:d)System.out.print(x+" ");
    }
}

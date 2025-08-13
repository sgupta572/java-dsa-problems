import java.util.*;
public class BFSGraph{
    static void bfs(List<List<Integer>>g,int s){
        boolean[]v=new boolean[g.size()];
        Queue<Integer>q=new LinkedList<>();q.add(s);v[s]=true;
        while(!q.isEmpty()){
            int x=q.poll();System.out.print(x+" ");
            for(int y:g.get(x))if(!v[y]){v[y]=true;q.add(y);}
        }
    }
    public static void main(String[]args){
        List<List<Integer>>g=new ArrayList<>();
        for(int i=0;i<5;i++)g.add(new ArrayList<>());
        g.get(0).add(1);g.get(0).add(2);g.get(1).add(3);g.get(2).add(4);
        bfs(g,0);
    }
}

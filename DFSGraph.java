import java.util.*;
public class DFSGraph{
    static void dfs(List<List<Integer>>g,int s,boolean[]v){
        v[s]=true;System.out.print(s+" ");
        for(int y:g.get(s))if(!v[y])dfs(g,y,v);
    }
    public static void main(String[]args){
        List<List<Integer>>g=new ArrayList<>();
        for(int i=0;i<5;i++)g.add(new ArrayList<>());
        g.get(0).add(1);g.get(0).add(2);g.get(1).add(3);g.get(2).add(4);
        boolean[]v=new boolean[5];dfs(g,0,v);
    }
}

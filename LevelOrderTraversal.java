import java.util.*;
public class LevelOrderTraversal{
    static class N{int v;N l,r;N(int v){this.v=v;}}
    static java.util.List<java.util.List<Integer>>lvl(N r){
        List<List<Integer>>res=new ArrayList<>();if(r==null)return res;
        Queue<N>q=new LinkedList<>();q.add(r);
        while(!q.isEmpty()){
            int n=q.size();List<Integer>t=new ArrayList<>();
            for(int i=0;i<n;i++){N x=q.poll();t.add(x.v);if(x.l!=null)q.add(x.l);if(x.r!=null)q.add(x.r);}
            res.add(t);
        }
        return res;
    }
    public static void main(String[]args){
        N a=new N(3);a.l=new N(9);a.r=new N(20);a.r.l=new N(15);a.r.r=new N(7);
        System.out.println(lvl(a));
    }
}

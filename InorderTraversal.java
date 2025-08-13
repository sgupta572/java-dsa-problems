import java.util.*;
public class InorderTraversal{
    static class N{int v;N l,r;N(int v){this.v=v;}}
    static java.util.List<Integer>in(N r){
        List<Integer>res=new ArrayList<>();Stack<N>s=new Stack<>();N c=r;
        while(c!=null||!s.isEmpty()){
            while(c!=null){s.push(c);c=c.l;}
            c=s.pop();res.add(c.v);c=c.r;
        }
        return res;
    }
    public static void main(String[]args){
        N a=new N(1);a.r=new N(2);a.r.l=new N(3);
        System.out.println(in(a));
    }
}

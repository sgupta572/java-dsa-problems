public class LowestCommonAncestorBST{
    static class N{int v;N l,r;N(int v){this.v=v;}}
    static N lca(N r,N p,N q){
        while(r!=null){
            if(p.v<r.v&&q.v<r.v)r=r.l;
            else if(p.v>r.v&&q.v>r.v)r=r.r;
            else return r;
        }
        return null;
    }
    public static void main(String[]args){
        N a=new N(6);a.l=new N(2);a.r=new N(8);a.l.l=new N(0);a.l.r=new N(4);
        System.out.println(lca(a,a.l,a.r).v);
    }
}

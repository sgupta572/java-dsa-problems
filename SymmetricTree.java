public class SymmetricTree{
    static class N{int v;N l,r;N(int v){this.v=v;}}
    static boolean sym(N r){return r==null||eq(r.l,r.r);}
    static boolean eq(N a,N b){
        if(a==null||b==null)return a==b;
        return a.v==b.v&&eq(a.l,b.r)&&eq(a.r,b.l);
    }
    public static void main(String[]args){
        N a=new N(1);a.l=new N(2);a.r=new N(2);a.l.l=new N(3);a.r.r=new N(3);
        System.out.println(sym(a));
    }
}

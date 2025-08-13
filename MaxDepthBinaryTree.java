public class MaxDepthBinaryTree{
    static class N{int v;N l,r;N(int v){this.v=v;}}
    static int d(N r){return r==null?0:1+Math.max(d(r.l),d(r.r));}
    public static void main(String[]args){
        N a=new N(1);a.l=new N(2);a.r=new N(3);a.l.l=new N(4);
        System.out.println(d(a));
    }
}

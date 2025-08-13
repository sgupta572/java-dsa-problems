public class ValidateBST{
    static class N{int v;N l,r;N(int v){this.v=v;}}
    static boolean ok(N r){return chk(r,Long.MIN_VALUE,Long.MAX_VALUE);}
    static boolean chk(N n,long lo,long hi){
        if(n==null)return true;
        if(n.v<=lo||n.v>=hi)return false;
        return chk(n.l,lo,n.v)&&chk(n.r,n.v,hi);
    }
    public static void main(String[]args){
        N a=new N(2);a.l=new N(1);a.r=new N(3);
        System.out.println(ok(a));
    }
}

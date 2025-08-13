import java.util.*;
public class SerializeDeserializeBT{
    static class N{int v;N l,r;N(int v){this.v=v;}}
    public String ser(N r){
        StringBuilder sb=new StringBuilder();ser(r,sb);return sb.toString();
    }
    void ser(N n,StringBuilder sb){
        if(n==null){sb.append("#,");return;}sb.append(n.v).append(",");ser(n.l,sb);ser(n.r,sb);
    }
    int idx;String[]a;
    public N deser(String s){
        a=s.split(",");idx=0;return de();
    }
    N de(){
        if(idx>=a.length)return null;
        String x=a[idx++];if(x.equals("#"))return null;N n=new N(Integer.parseInt(x));n.l=de();n.r=de();return n;
    }
    public static void main(String[]args){
        N r=new N(1);r.l=new N(2);r.r=new N(3);SerializeDeserializeBT s=new SerializeDeserializeBT();
        String d=s.ser(r);System.out.println(d);N x=s.deser(d);System.out.println(x.v);
    }
}
